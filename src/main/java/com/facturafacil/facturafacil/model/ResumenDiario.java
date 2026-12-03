package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
/** Entidad de dominio: ResumenDiario. */
@Entity
@Table(name = "sf_resumen_diario")
public class ResumenDiario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    private LocalDate fechaGeneracion;
    private String ticketSunat;
    private String estado;
    private Integer cantidadBoletas;
    @Column(precision = 19, scale = 2)
    private BigDecimal totalBoletas;
    public ResumenDiario() { }
    public ResumenDiario(EmpresaEmisora empresaEmisora, LocalDate fechaGeneracion, String ticketSunat, String estado, Integer cantidadBoletas, BigDecimal totalBoletas) {
        this.empresaEmisora = empresaEmisora;
        this.fechaGeneracion = fechaGeneracion;
        this.ticketSunat = ticketSunat;
        this.estado = estado;
        this.cantidadBoletas = cantidadBoletas;
        this.totalBoletas = totalBoletas;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public LocalDate getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDate fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public String getTicketSunat() { return ticketSunat; }
    public void setTicketSunat(String ticketSunat) { this.ticketSunat = ticketSunat; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Integer getCantidadBoletas() { return cantidadBoletas; }
    public void setCantidadBoletas(Integer cantidadBoletas) { this.cantidadBoletas = cantidadBoletas; }
    public BigDecimal getTotalBoletas() { return totalBoletas; }
    public void setTotalBoletas(BigDecimal totalBoletas) { this.totalBoletas = totalBoletas; }
}
