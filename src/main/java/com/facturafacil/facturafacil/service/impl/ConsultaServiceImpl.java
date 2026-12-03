package com.facturafacil.facturafacil.service.impl;
import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.repository.*;
import com.facturafacil.facturafacil.service.ConsultaService;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class ConsultaServiceImpl implements ConsultaService {
    private final EmpresaEmisoraRepository empresas;
    private final ClienteReceptorRepository clientes;
    private final ProductoRepository productos;
    private final SerieComprobanteRepository series;
    private final MonedaRepository monedas;
    private final MetodoPagoRepository metodos;
    private final MotivoNotaCreditoRepository motivos;
    private final ComprobantePagoRepository comprobantes;
    private final DetalleImpuestoRepository detalles;
    private final TipoDocumentoRepository documentos;
    private final CategoriaProductoRepository categorias;
    private final UnidadMedidaRepository unidades;
    public ConsultaServiceImpl(EmpresaEmisoraRepository empresas, ClienteReceptorRepository clientes,
            ProductoRepository productos, SerieComprobanteRepository series, MonedaRepository monedas,
            MetodoPagoRepository metodos, MotivoNotaCreditoRepository motivos, ComprobantePagoRepository comprobantes,
            DetalleImpuestoRepository detalles, TipoDocumentoRepository documentos, CategoriaProductoRepository categorias,
            UnidadMedidaRepository unidades) {
        this.empresas=empresas; this.clientes=clientes; this.productos=productos; this.series=series;
        this.monedas=monedas; this.metodos=metodos; this.motivos=motivos; this.comprobantes=comprobantes;
        this.detalles=detalles; this.documentos=documentos; this.categorias=categorias; this.unidades=unidades;
    }
    /** Catálogos necesarios para la interfaz de demostración. */
    @Override public Map<String,Object> catalogos() {
        return Map.ofEntries(Map.entry("empresas",empresas.findAll()), Map.entry("clientes",clientes.findAll()),
            Map.entry("productos",productos.findAll()), Map.entry("series",series.findAll()),
            Map.entry("monedas",monedas.findAll()), Map.entry("metodos",metodos.findAll()),
            Map.entry("motivos",motivos.findAll()), Map.entry("documentos",documentos.findAll()),
            Map.entry("categorias",categorias.findAll()), Map.entry("unidades",unidades.findAll()));
    }
    @Override public List<ComprobantePago> listar() { return comprobantes.findAll(); }
    @Override public List<DetalleImpuesto> detalles(Long id) { return detalles.findByComprobantePagoId(id); }
    /** Valida formato, sin consultar el padrón oficial. */
    @Override @Transactional public ClienteReceptor registrar(ClienteNuevo c) { return guardarCliente(new ClienteReceptor(),c); }
    @Override @Transactional public ClienteReceptor actualizarCliente(Long id,ClienteNuevo c) {
        var anterior=buscar(clientes,id);
        if(c==null || !anterior.getEmpresaEmisora().getId().equals(c.empresaId())) throw new IllegalArgumentException("No puede cambiar de empresa");
        if(comprobantes.findAll().stream().anyMatch(x->x.getClienteReceptor().getId().equals(id))) throw new IllegalArgumentException("Cliente con comprobantes: conserve sus datos históricos");
        return guardarCliente(anterior,c);
    }
    private ClienteReceptor guardarCliente(ClienteReceptor destino,ClienteNuevo c) {
        if(c==null || c.empresaId()==null || c.tipoDocumento()==null || c.numeroDocumento()==null || c.razonSocial()==null || c.razonSocial().isBlank() ||
            !("DNI".equals(c.tipoDocumento()) && c.numeroDocumento().matches("[0-9]{8}") || "RUC".equals(c.tipoDocumento()) && c.numeroDocumento().matches("[0-9]{11}")))
            throw new IllegalArgumentException("Documento o nombre inválido");
        var tipo=documentos.findByCodigo(c.tipoDocumento()).orElseThrow(()->new IllegalArgumentException("Tipo inexistente"));
        if(clientes.findAll().stream().anyMatch(x->!Objects.equals(x.getId(),destino.getId()) && x.getEmpresaEmisora().getId().equals(c.empresaId()) && x.getTipoDocumento().getId().equals(tipo.getId()) && x.getNumeroDocumento().equals(c.numeroDocumento()))) throw new IllegalArgumentException("Cliente ya registrado");
        destino.setEmpresaEmisora(buscar(empresas,c.empresaId())); destino.setTipoDocumento(tipo);
        destino.setNumeroDocumento(c.numeroDocumento()); destino.setRazonSocial(c.razonSocial().trim()); destino.setDireccion(c.direccion()); destino.setEmail(c.email());
        return clientes.save(destino);
    }
    /** Registra un artículo con precio antes del impuesto. */
    @Override @Transactional public Producto registrarProducto(ProductoNuevo p) { return guardarProducto(new Producto(),p); }
    @Override @Transactional public Producto actualizarProducto(Long id,ProductoNuevo p) {
        var anterior=buscar(productos,id);
        if(p==null || !anterior.getEmpresaEmisora().getId().equals(p.empresaId())) throw new IllegalArgumentException("No puede cambiar de empresa");
        return guardarProducto(anterior,p);
    }
    private Producto guardarProducto(Producto destino,ProductoNuevo p) {
        if(p==null || p.codigo()==null || p.codigo().isBlank() || p.descripcion()==null || p.descripcion().isBlank() || p.precioUnitario()==null || p.precioUnitario().signum()<=0 || p.precioUnitario().scale()>2) throw new IllegalArgumentException("Código, descripción y precio positivo requeridos");
        var e=buscar(empresas,p.empresaId()); var cat=buscar(categorias,p.categoriaId());
        if(!e.getId().equals(cat.getEmpresaEmisora().getId())) throw new IllegalArgumentException("Categoría de otra empresa");
        if(productos.findAll().stream().anyMatch(x->!Objects.equals(x.getId(),destino.getId()) && x.getEmpresaEmisora().getId().equals(e.getId()) && x.getCodigo().equalsIgnoreCase(p.codigo().trim()))) throw new IllegalArgumentException("Código de producto duplicado");
        destino.setEmpresaEmisora(e); destino.setCategoria(cat); destino.setUnidadMedida(buscar(unidades,p.unidadId()));
        destino.setCodigo(p.codigo().trim()); destino.setDescripcion(p.descripcion().trim()); destino.setPrecioUnitario(p.precioUnitario());
        return productos.save(destino);
    }
    private static <T> T buscar(JpaRepository<T,Long> repo,Long id) {
        if(id==null) throw new IllegalArgumentException("Identificador requerido");
        return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Registro inexistente: "+id));
    }
}
