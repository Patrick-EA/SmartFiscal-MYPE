package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: SerieComprobante. */
@Entity
@Table(name = "sf_serie_comprobante")
public class SerieComprobante {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional = false)
    private Sucursal sucursal;
    private String serie;
    private String tipoComprobante;
    private Integer ultimoNumero;
    public SerieComprobante() { }
    public SerieComprobante(EmpresaEmisora empresaEmisora, Sucursal sucursal, String serie, String tipoComprobante, Integer ultimoNumero) {
        this.empresaEmisora = empresaEmisora;
        this.sucursal = sucursal;
        this.serie = serie;
        this.tipoComprobante = tipoComprobante;
        this.ultimoNumero = ultimoNumero;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public Sucursal getSucursal() { return sucursal; }
    public void setSucursal(Sucursal sucursal) { this.sucursal = sucursal; }
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    public String getTipoComprobante() { return tipoComprobante; }
    public void setTipoComprobante(String tipoComprobante) { this.tipoComprobante = tipoComprobante; }
    public Integer getUltimoNumero() { return ultimoNumero; }
    public void setUltimoNumero(Integer ultimoNumero) { this.ultimoNumero = ultimoNumero; }
}
