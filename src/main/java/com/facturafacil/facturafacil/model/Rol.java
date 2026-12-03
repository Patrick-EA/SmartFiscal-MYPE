package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: Rol. */
@Entity
@Table(name = "sf_rol")
public class Rol {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    @ManyToMany(fetch=FetchType.EAGER)
    private java.util.Set<Permiso> permisos = new java.util.LinkedHashSet<>();
    public Rol() { }
    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    public java.util.Set<Permiso> getPermisos() { return permisos; }
    public void setPermisos(java.util.Set<Permiso> permisos) { this.permisos = permisos; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
