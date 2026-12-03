package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.time.*;
/** Entidad de dominio: EventoBitacora. */
@Entity
@Table(name = "sf_evento_bitacora")
public class EventoBitacora {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional = false)
    private Usuario usuario;
    private String accion;
    private LocalDateTime fecha;
    public EventoBitacora() { }
    public EventoBitacora(EmpresaEmisora empresaEmisora, Usuario usuario, String accion, LocalDateTime fecha) {
        this.empresaEmisora = empresaEmisora;
        this.usuario = usuario;
        this.accion = accion;
        this.fecha = fecha;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
}
