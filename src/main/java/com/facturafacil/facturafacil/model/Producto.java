package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
/** Entidad de dominio: Producto. */
@Entity
@Table(name = "sf_producto")
public class Producto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional = false)
    private CategoriaProducto categoria;
    @ManyToOne(optional = false)
    private UnidadMedida unidadMedida;
    private String codigo;
    private String descripcion;
    @Column(precision = 19, scale = 2)
    private BigDecimal precioUnitario;
    public Producto() { }
    public Producto(EmpresaEmisora empresaEmisora, CategoriaProducto categoria, UnidadMedida unidadMedida, String codigo, String descripcion, BigDecimal precioUnitario) {
        this.empresaEmisora = empresaEmisora;
        this.categoria = categoria;
        this.unidadMedida = unidadMedida;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }
    public UnidadMedida getUnidadMedida() { return unidadMedida; }
    public void setUnidadMedida(UnidadMedida unidadMedida) { this.unidadMedida = unidadMedida; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
}
