package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.time.*;
/** Entidad de dominio: EnvioComprobante. */
@Entity
@Table(name = "sf_envio_comprobante")
public class EnvioComprobante {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private ComprobantePago comprobantePago;
    private String ticket;
    private String resultado;
    private LocalDateTime fechaEnvio;
    public EnvioComprobante() { }
    public EnvioComprobante(ComprobantePago comprobantePago, String ticket, String resultado, LocalDateTime fechaEnvio) {
        this.comprobantePago = comprobantePago;
        this.ticket = ticket;
        this.resultado = resultado;
        this.fechaEnvio = fechaEnvio;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ComprobantePago getComprobantePago() { return comprobantePago; }
    public void setComprobantePago(ComprobantePago comprobantePago) { this.comprobantePago = comprobantePago; }
    public String getTicket() { return ticket; }
    public void setTicket(String ticket) { this.ticket = ticket; }
    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }
    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) { this.fechaEnvio = fechaEnvio; }
}
