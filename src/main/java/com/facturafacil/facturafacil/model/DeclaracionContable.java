package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
/** Entidad de dominio: DeclaracionContable. */
@Entity
@Table(name = "sf_declaracion_contable")
public class DeclaracionContable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    private String periodo;
    @Column(precision = 19, scale = 2)
    private BigDecimal totalIgvMes;
    private String estadoEnvio;
    public DeclaracionContable() { }
    public DeclaracionContable(EmpresaEmisora empresaEmisora, String periodo, BigDecimal totalIgvMes, String estadoEnvio) {
        this.empresaEmisora = empresaEmisora;
        this.periodo = periodo;
        this.totalIgvMes = totalIgvMes;
        this.estadoEnvio = estadoEnvio;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public BigDecimal getTotalIgvMes() { return totalIgvMes; }
    public void setTotalIgvMes(BigDecimal totalIgvMes) { this.totalIgvMes = totalIgvMes; }
    public String getEstadoEnvio() { return estadoEnvio; }
    public void setEstadoEnvio(String estadoEnvio) { this.estadoEnvio = estadoEnvio; }
}
