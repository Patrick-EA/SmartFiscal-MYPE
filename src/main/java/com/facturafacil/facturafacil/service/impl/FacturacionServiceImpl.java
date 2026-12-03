package com.facturafacil.facturafacil.service.impl;
import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.repository.*;
import java.math.*;
import java.time.*;
import java.util.*;
import com.facturafacil.facturafacil.service.FacturacionService;
import com.facturafacil.facturafacil.pattern.factory.*;
import com.facturafacil.facturafacil.pattern.adapter.*;
import com.facturafacil.facturafacil.pattern.strategy.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class FacturacionServiceImpl implements FacturacionService {
    private final ComprobantePagoRepository comprobantes;
    private final DetalleImpuestoRepository detalles;
    private final SerieComprobanteRepository series;
    private final ClienteReceptorRepository clientes;
    private final ProductoRepository productos;
    private final MonedaRepository monedas;
    private final EnvioComprobanteRepository envios;
    private final PagoRepository pagos;
    private final MetodoPagoRepository metodos;
    private final NotaCreditoRepository notas;
    private final MotivoNotaCreditoRepository motivos;
    private final ProveedorEnvio proveedor;
    private final TipoImpuestoRepository impuestos;
    private final RespuestaSunatRepository respuestas;
    private final CuotaPagoRepository cuotas;
    private final EventoBitacoraRepository eventos;
    private final UsuarioRepository usuarios;
    public FacturacionServiceImpl(
            ComprobantePagoRepository comprobantes,
            DetalleImpuestoRepository detalles,
            SerieComprobanteRepository series,
            ClienteReceptorRepository clientes,
            ProductoRepository productos,
            MonedaRepository monedas,
            EnvioComprobanteRepository envios,
            PagoRepository pagos,
            MetodoPagoRepository metodos,
            NotaCreditoRepository notas,
            MotivoNotaCreditoRepository motivos,
            ProveedorEnvio proveedor,
            TipoImpuestoRepository impuestos,
            RespuestaSunatRepository respuestas,
            CuotaPagoRepository cuotas,
            EventoBitacoraRepository eventos,
            UsuarioRepository usuarios) {
        this.comprobantes = comprobantes;
        this.detalles = detalles;
        this.series = series;
        this.clientes = clientes;
        this.productos = productos;
        this.monedas = monedas;
        this.envios = envios;
        this.pagos = pagos;
        this.metodos = metodos;
        this.notas = notas;
        this.motivos = motivos;
        this.proveedor = proveedor;
        this.impuestos = impuestos;
        this.respuestas = respuestas;
        this.cuotas = cuotas;
        this.eventos = eventos;
        this.usuarios = usuarios;
    }
    /** Registra una venta y sus detalles en una sola transacción. */
    @Override @Transactional public ComprobantePago emitir(Emision s) {
        if (s == null || s.serieId() == null || s.lineas() == null || s.lineas().isEmpty()) throw new IllegalArgumentException("Agregue productos");
        SerieComprobante serie = series.bloquear(s.serieId()).orElseThrow(() -> new IllegalArgumentException("Serie inexistente"));
        ClienteReceptor cliente = buscar(clientes,s.clienteId());
        EmpresaEmisora empresa=serie.getEmpresaEmisora();
        if (!empresa.getId().equals(cliente.getEmpresaEmisora().getId())) throw new IllegalArgumentException("Cliente de otra empresa");
        if ("FACTURA".equals(serie.getTipoComprobante()) && !"RUC".equals(cliente.getTipoDocumento().getCodigo())) throw new IllegalArgumentException("La factura requiere cliente con RUC en esta demo");
        serie.setUltimoNumero(serie.getUltimoNumero()+1);
        ComprobanteFactory factory = "FACTURA".equals(serie.getTipoComprobante()) ? new FacturaFactory() : new BoletaFactory();
        ComprobantePago c=comprobantes.save(factory.crear(empresa,cliente,serie,buscar(monedas,s.monedaId())));
        BigDecimal total=BigDecimal.ZERO;
        for (Linea l : s.lineas()) {
            if(l==null) throw new IllegalArgumentException("Línea inválida");
            Producto p=buscar(productos,l.productoId());
            if (!empresa.getId().equals(p.getEmpresaEmisora().getId()) || l.cantidad()==null || l.cantidad().signum()<=0 || l.cantidad().scale()>2 || p.getPrecioUnitario().signum()<0) throw new IllegalArgumentException("Producto o cantidad inválida");
            BigDecimal subtotal=p.getPrecioUnitario().multiply(l.cantidad()).setScale(2,RoundingMode.HALF_UP);
            CalculoImpuesto estrategia=l.sinIgv()?new SinIgv():new IgvGeneral();
            BigDecimal igv=estrategia.calcular(subtotal);
            var tipo=impuestos.findByNombre(l.sinIgv()?"SIN_IGV":"IGV_GENERAL").orElseThrow(()->new IllegalArgumentException("Impuesto no configurado"));
            detalles.save(new DetalleImpuesto(c,p,p.getDescripcion(),l.cantidad(),p.getPrecioUnitario(),subtotal,igv,tipo));
            total=total.add(subtotal).add(igv);
        }
        c.setTotal(total); registrarEvento(c,"EMISION"); return comprobantes.save(c);
    }
    /** Registra únicamente un envío simulado. */
    @Override @Transactional public EnvioComprobante enviar(Long id) {
        ComprobantePago c=comprobantes.bloquear(id).orElseThrow(()->new IllegalArgumentException("Comprobante inexistente"));
        if (!envios.findByComprobantePagoId(id).isEmpty()) throw new IllegalArgumentException("Ya enviado en la demo");
        String ticket=proveedor.enviar(c); c.setEstadoSunat("SIMULADO");
        var envio=envios.save(new EnvioComprobante(c,ticket,"SIMULADO",LocalDateTime.now()));
        respuestas.save(new RespuestaSunat(envio,"SIM-OK","Aceptación ficticia, sin validez tributaria",LocalDateTime.now()));
        registrarEvento(c,"ENVIO_SIMULADO");
        return envio;
    }
    @Override @Transactional public Pago pagar(Long id,Long metodoId,BigDecimal monto) {
        ComprobantePago c=comprobantes.bloquear(id).orElseThrow(()->new IllegalArgumentException("Comprobante inexistente")); validarMonto(monto);
        BigDecimal pagado=totalPagado(id);
        BigDecimal acreditado=totalAcreditado(id);
        if (pagado.add(monto).add(acreditado).compareTo(c.getTotal())>0) throw new IllegalArgumentException("Monto supera el saldo");
        var pago=pagos.save(new Pago(c,buscar(metodos,metodoId),monto,LocalDateTime.now()));
        BigDecimal aplicado=pagado.add(monto);
        for(var cuota:cuotas.findByComprobantePagoIdOrderByNumeroCuotaAsc(id)) {
            cuota.setEstado(aplicado.compareTo(cuota.getMonto())>=0?"PAGADA":aplicado.signum()>0?"PARCIAL":"PENDIENTE");
            aplicado=aplicado.subtract(cuota.getMonto()).max(BigDecimal.ZERO);
        }
        registrarEvento(c,"PAGO"); return pago;
    }
    @Override @Transactional public NotaCredito acreditar(Long id,Long motivoId,BigDecimal monto) {
        ComprobantePago c=comprobantes.bloquear(id).orElseThrow(()->new IllegalArgumentException("Comprobante inexistente")); validarMonto(monto);
        if(!cuotas.findByComprobantePagoIdOrderByNumeroCuotaAsc(id).isEmpty()) throw new IllegalArgumentException("Ajuste interno no disponible tras programar cuotas");
        BigDecimal acumulado=totalAcreditado(id);
        BigDecimal pagado=totalPagado(id);
        if (acumulado.add(monto).add(pagado).compareTo(c.getTotal())>0) throw new IllegalArgumentException("Crédito supera el saldo no pagado");
        var nota=notas.save(new NotaCredito(c,buscar(motivos,motivoId),monto,LocalDateTime.now()));
        registrarEvento(c,"NOTA_INTERNA"); return nota;
    }
    /** Divide el total en cuotas mensuales, antes de registrar pagos o ajustes. */
    @Override @Transactional public List<CuotaPago> programarCuotas(Long id,int numero,LocalDate primerVencimiento) {
        var c=comprobantes.bloquear(id).orElseThrow(()->new IllegalArgumentException("Comprobante inexistente"));
        if(numero<1||numero>12||primerVencimiento==null||primerVencimiento.isBefore(c.getFechaEmision().toLocalDate())) throw new IllegalArgumentException("Indique de 1 a 12 cuotas y fecha válida");
        if(!cuotas.findByComprobantePagoIdOrderByNumeroCuotaAsc(id).isEmpty()||!pagos.findByComprobantePagoId(id).isEmpty()||!notas.findByComprobantePagoId(id).isEmpty()) throw new IllegalArgumentException("Programe cuotas antes de pagos y ajustes, una sola vez");
        BigDecimal base=c.getTotal().divide(BigDecimal.valueOf(numero),2,RoundingMode.DOWN);
        if(base.signum()<=0) throw new IllegalArgumentException("Total insuficiente para cuotas");
        List<CuotaPago> lista=new ArrayList<>();
        for(int i=1;i<=numero;i++) {
            BigDecimal monto=i==numero?c.getTotal().subtract(base.multiply(BigDecimal.valueOf(numero-1))):base;
            lista.add(cuotas.save(new CuotaPago(c,i,monto,primerVencimiento.plusMonths(i-1),"PENDIENTE")));
        }
        registrarEvento(c,"CUOTAS"); return lista;
    }
    @Override public List<CuotaPago> consultarCuotas(Long id) {return cuotas.findByComprobantePagoIdOrderByNumeroCuotaAsc(id);}
    @Override public RespuestaSunat consultarRespuesta(Long id) {return respuestas.findByEnvioComprobante_ComprobantePago_Id(id).orElseThrow(()->new IllegalArgumentException("Sin respuesta simulada"));}
    private BigDecimal totalPagado(Long id) {
        return pagos.findByComprobantePagoId(id).stream()
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal totalAcreditado(Long id) {
        return notas.findByComprobantePagoId(id).stream()
                .map(NotaCredito::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void registrarEvento(ComprobantePago c,String accion) {
        usuarios.findAll().stream().filter(u->u.getEmpresaEmisora().getId().equals(c.getEmpresaEmisora().getId())).findFirst().ifPresent(u->eventos.save(new EventoBitacora(c.getEmpresaEmisora(),u,accion+" "+c.getSerie()+"-"+c.getNumero(),LocalDateTime.now())));
    }
    private static void validarMonto(BigDecimal m) { if(m==null||m.signum()<=0||m.scale()>2) throw new IllegalArgumentException("Monto positivo con máximo dos decimales"); }
    private static <T> T buscar(org.springframework.data.jpa.repository.JpaRepository<T,Long> repo,Long id) { if(id==null) throw new IllegalArgumentException("Identificador requerido"); return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Registro inexistente: "+id)); }
}
