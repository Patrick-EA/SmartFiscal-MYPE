package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: Usuario. */
@Entity
@Table(name = "sf_usuario")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional = false)
    private Rol rol;
    private String nombre;
    private String correo;
    public Usuario() { }
    public Usuario(EmpresaEmisora empresaEmisora, Rol rol, String nombre, String correo) {
        this.empresaEmisora = empresaEmisora;
        this.rol = rol;
        this.nombre = nombre;
        this.correo = correo;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
