package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: Sucursal. */
@Entity
@Table(name = "sf_sucursal")
public class Sucursal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    private String nombre;
    private String direccion;
    public Sucursal() { }
    public Sucursal(EmpresaEmisora empresaEmisora, String nombre, String direccion) {
        this.empresaEmisora = empresaEmisora;
        this.nombre = nombre;
        this.direccion = direccion;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
