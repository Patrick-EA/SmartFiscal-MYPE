package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;

/** Entidad de dominio: CuotaPago. */
@Entity
@Table(name="sf_cuota_pago")
public class CuotaPago {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false)
    private ComprobantePago comprobantePago;
    private Integer numeroCuota;
    @Column(precision=19,scale=2,nullable=false)
    private BigDecimal monto;
    private LocalDate fechaVencimiento;
    private String estado;
    public CuotaPago() {}
    public CuotaPago(ComprobantePago comprobantePago, Integer numeroCuota, BigDecimal monto, LocalDate fechaVencimiento, String estado) {
        this.comprobantePago = comprobantePago;
        this.numeroCuota = numeroCuota;
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ComprobantePago getComprobantePago() { return comprobantePago; }
    public void setComprobantePago(ComprobantePago comprobantePago) { this.comprobantePago = comprobantePago; }
    public Integer getNumeroCuota() { return numeroCuota; }
    public void setNumeroCuota(Integer numeroCuota) { this.numeroCuota = numeroCuota; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
