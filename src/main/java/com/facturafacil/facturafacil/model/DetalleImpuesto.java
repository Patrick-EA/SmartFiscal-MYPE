package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
/** Entidad de dominio: DetalleImpuesto. */
@Entity
@Table(name = "sf_detalle_impuesto")
public class DetalleImpuesto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private ComprobantePago comprobantePago;
    @ManyToOne(optional = false)
    private Producto producto;
    private String descripcion;
    @Column(precision = 19, scale = 2)
    private BigDecimal cantidad;
    @Column(precision = 19, scale = 2)
    private BigDecimal precioUnitario;
    @Column(precision = 19, scale = 2)
    private BigDecimal subtotal;
    @Column(precision = 19, scale = 2)
    private BigDecimal igv;
    @ManyToOne(optional=false)
    private TipoImpuesto tipoImpuesto;
    public DetalleImpuesto() { }
    public DetalleImpuesto(ComprobantePago comprobantePago, Producto producto, String descripcion, BigDecimal cantidad, BigDecimal precioUnitario, BigDecimal subtotal, BigDecimal igv, TipoImpuesto tipoImpuesto) {
        this.comprobantePago = comprobantePago;
        this.producto = producto;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
        this.igv = igv;
        this.tipoImpuesto = tipoImpuesto;
    }
    public TipoImpuesto getTipoImpuesto() { return tipoImpuesto; }
    public void setTipoImpuesto(TipoImpuesto tipoImpuesto) { this.tipoImpuesto = tipoImpuesto; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ComprobantePago getComprobantePago() { return comprobantePago; }
    public void setComprobantePago(ComprobantePago comprobantePago) { this.comprobantePago = comprobantePago; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getCantidad() { return cantidad; }
    public void setCantidad(BigDecimal cantidad) { this.cantidad = cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public BigDecimal getIgv() { return igv; }
    public void setIgv(BigDecimal igv) { this.igv = igv; }
}
