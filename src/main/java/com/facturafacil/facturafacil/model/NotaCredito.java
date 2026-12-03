package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
/** Entidad de dominio: NotaCredito. */
@Entity
@Table(name = "sf_nota_credito")
public class NotaCredito {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private ComprobantePago comprobantePago;
    @ManyToOne(optional = false)
    private MotivoNotaCredito motivo;
    @Column(precision = 19, scale = 2)
    private BigDecimal monto;
    private LocalDateTime fechaEmision;
    public NotaCredito() { }
    public NotaCredito(ComprobantePago comprobantePago, MotivoNotaCredito motivo, BigDecimal monto, LocalDateTime fechaEmision) {
        this.comprobantePago = comprobantePago;
        this.motivo = motivo;
        this.monto = monto;
        this.fechaEmision = fechaEmision;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ComprobantePago getComprobantePago() { return comprobantePago; }
    public void setComprobantePago(ComprobantePago comprobantePago) { this.comprobantePago = comprobantePago; }
    public MotivoNotaCredito getMotivo() { return motivo; }
    public void setMotivo(MotivoNotaCredito motivo) { this.motivo = motivo; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }
}
