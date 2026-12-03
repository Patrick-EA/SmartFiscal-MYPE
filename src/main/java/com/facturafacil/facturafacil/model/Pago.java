package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
/** Entidad de dominio: Pago. */
@Entity
@Table(name = "sf_pago")
public class Pago {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private ComprobantePago comprobantePago;
    @ManyToOne(optional = false)
    private MetodoPago metodoPago;
    @Column(precision = 19, scale = 2)
    private BigDecimal monto;
    private LocalDateTime fechaPago;
    public Pago() { }
    public Pago(ComprobantePago comprobantePago, MetodoPago metodoPago, BigDecimal monto, LocalDateTime fechaPago) {
        this.comprobantePago = comprobantePago;
        this.metodoPago = metodoPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ComprobantePago getComprobantePago() { return comprobantePago; }
    public void setComprobantePago(ComprobantePago comprobantePago) { this.comprobantePago = comprobantePago; }
    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public LocalDateTime getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }
}
