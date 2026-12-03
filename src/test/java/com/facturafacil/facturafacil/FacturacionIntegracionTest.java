package com.facturafacil.facturafacil;
import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.repository.*;
import java.math.*;
import java.time.*;
import java.util.*;
import com.facturafacil.facturafacil.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class FacturacionIntegracionTest {
    @Autowired ConsultaService consultas; @Autowired FacturacionService servicio; @Autowired ReporteService reportes;
    @Autowired ClienteReceptorRepository clientes; @Autowired SerieComprobanteRepository series;
    @Autowired MonedaRepository monedas; @Autowired ProductoRepository productos; @Autowired MetodoPagoRepository metodos;
    @Autowired DetalleImpuestoRepository detalles; @Autowired MotivoNotaCreditoRepository motivos;
    @Test void registraProductoClienteFacturaYCuotas() {
        var cat=consultas.catalogos();
        var e=((EmpresaEmisora)((List<?>)cat.get("empresas")).getFirst());
        var categoria=((CategoriaProducto)((List<?>)cat.get("categorias")).getFirst());
        var unidad=((UnidadMedida)((List<?>)cat.get("unidades")).getFirst());
        var cliente=consultas.registrar(new ConsultaService.ClienteNuevo(e.getId(),"RUC","20000000003","Cliente prueba","",""));
        var p=consultas.registrarProducto(new ConsultaService.ProductoNuevo(e.getId(),categoria.getId(),unidad.getId(),"TEST-01","Artículo prueba",new BigDecimal("100.00")));
        var serie=series.findAll().stream().filter(x->"FACTURA".equals(x.getTipoComprobante())).findFirst().orElseThrow();
        var c=servicio.emitir(new FacturacionService.Emision(cliente.getId(),serie.getId(),monedas.findAll().getFirst().getId(),List.of(new FacturacionService.Linea(p.getId(),BigDecimal.ONE,false))));
        assertEquals(0,new BigDecimal("118.00").compareTo(c.getTotal()));
        assertEquals("IGV_GENERAL",detalles.findByComprobantePagoId(c.getId()).getFirst().getTipoImpuesto().getNombre());
        var plan=servicio.programarCuotas(c.getId(),2,LocalDate.now());
        assertEquals(2,plan.size()); assertEquals(0,new BigDecimal("59.00").compareTo(plan.getFirst().getMonto()));
        servicio.pagar(c.getId(),metodos.findAll().getFirst().getId(),new BigDecimal("59.00"));
        assertEquals("PAGADA",servicio.consultarCuotas(c.getId()).getFirst().getEstado());
        assertEquals("PENDIENTE",servicio.consultarCuotas(c.getId()).getLast().getEstado());
        servicio.enviar(c.getId()); assertEquals("SIM-OK",servicio.consultarRespuesta(c.getId()).getCodigo());
        assertThrows(IllegalArgumentException.class,()->consultas.registrar(new ConsultaService.ClienteNuevo(e.getId(),"DNI","123","Nombre","","")));
    }
    @Test void emiteEnviaPagaYReporta() {
        var cliente=clientes.findAll().stream().filter(c->"DNI".equals(c.getTipoDocumento().getCodigo())).findFirst().orElseThrow();
        var serie=series.findAll().stream().filter(s->"BOLETA".equals(s.getTipoComprobante())).findFirst().orElseThrow();
        var p=productos.findAll().stream().filter(x->"P001".equals(x.getCodigo())).findFirst().orElseThrow();
        var c=servicio.emitir(new FacturacionService.Emision(cliente.getId(),serie.getId(),monedas.findAll().get(0).getId(),List.of(new FacturacionService.Linea(p.getId(),new BigDecimal("2"),false))));
        assertEquals(0,new BigDecimal("59.00").compareTo(c.getTotal())); assertEquals(1,detalles.findByComprobantePagoId(c.getId()).size());
        assertEquals("SIMULADO",servicio.enviar(c.getId()).getResultado());
        assertThrows(IllegalArgumentException.class,()->servicio.enviar(c.getId()));
        servicio.acreditar(c.getId(),motivos.findAll().get(0).getId(),new BigDecimal("9.00"));
        servicio.pagar(c.getId(),metodos.findAll().get(0).getId(),new BigDecimal("50.00"));
        assertThrows(IllegalArgumentException.class,()->servicio.pagar(c.getId(),metodos.findAll().get(0).getId(),BigDecimal.ONE));
        assertTrue(reportes.resumen(cliente.getEmpresaEmisora().getId(),LocalDate.now()).getCantidadBoletas()>=1);
        assertTrue(reportes.declaracion(cliente.getEmpresaEmisora().getId(),YearMonth.now()).getTotalIgvMes().signum()>0);
    }
}
