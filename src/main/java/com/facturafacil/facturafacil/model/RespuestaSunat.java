package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.time.*;

/** Entidad de dominio: RespuestaSunat. */
@Entity
@Table(name="sf_respuesta_sunat")
public class RespuestaSunat {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional=false)
    private EnvioComprobante envioComprobante;
    private String codigo;
    private String mensaje;
    private LocalDateTime fechaRespuesta;
    public RespuestaSunat() {}
    public RespuestaSunat(EnvioComprobante envioComprobante, String codigo, String mensaje, LocalDateTime fechaRespuesta) {
        this.envioComprobante = envioComprobante;
        this.codigo = codigo;
        this.mensaje = mensaje;
        this.fechaRespuesta = fechaRespuesta;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EnvioComprobante getEnvioComprobante() { return envioComprobante; }
    public void setEnvioComprobante(EnvioComprobante envioComprobante) { this.envioComprobante = envioComprobante; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public LocalDateTime getFechaRespuesta() { return fechaRespuesta; }
    public void setFechaRespuesta(LocalDateTime fechaRespuesta) { this.fechaRespuesta = fechaRespuesta; }
}
