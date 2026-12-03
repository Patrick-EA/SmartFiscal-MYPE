package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: CategoriaProducto. */
@Entity
@Table(name = "sf_categoria_producto")
public class CategoriaProducto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    private String nombre;
    public CategoriaProducto() { }
    public CategoriaProducto(EmpresaEmisora empresaEmisora, String nombre) {
        this.empresaEmisora = empresaEmisora;
        this.nombre = nombre;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
