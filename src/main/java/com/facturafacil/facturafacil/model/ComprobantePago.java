package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
/** Entidad de dominio: ComprobantePago. */
@Entity
@Table(name = "sf_comprobante_pago")
public class ComprobantePago {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional = false)
    private ClienteReceptor clienteReceptor;
    @ManyToOne(optional = false)
    private SerieComprobante serieComprobante;
    @ManyToOne(optional = false)
    private Moneda moneda;
    @ManyToOne(optional = false)
    private Sucursal sucursal;
    private String serie;
    private Integer numero;
    private LocalDateTime fechaEmision;
    private String tipoComprobante;
    private String estadoSunat;
    @Column(precision = 19, scale = 2)
    private BigDecimal total;
    public ComprobantePago() { }
    public ComprobantePago(EmpresaEmisora empresaEmisora, ClienteReceptor clienteReceptor, SerieComprobante serieComprobante, Moneda moneda, Sucursal sucursal, String serie, Integer numero, LocalDateTime fechaEmision, String tipoComprobante, String estadoSunat, BigDecimal total) {
        this.empresaEmisora = empresaEmisora;
        this.clienteReceptor = clienteReceptor;
        this.serieComprobante = serieComprobante;
        this.moneda = moneda;
        this.sucursal = sucursal;
        this.serie = serie;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.tipoComprobante = tipoComprobante;
        this.estadoSunat = estadoSunat;
        this.total = total;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public ClienteReceptor getClienteReceptor() { return clienteReceptor; }
    public void setClienteReceptor(ClienteReceptor clienteReceptor) { this.clienteReceptor = clienteReceptor; }
    public SerieComprobante getSerieComprobante() { return serieComprobante; }
    public void setSerieComprobante(SerieComprobante serieComprobante) { this.serieComprobante = serieComprobante; }
    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }
    public Sucursal getSucursal() { return sucursal; }
    public void setSucursal(Sucursal sucursal) { this.sucursal = sucursal; }
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }
    public String getTipoComprobante() { return tipoComprobante; }
    public void setTipoComprobante(String tipoComprobante) { this.tipoComprobante = tipoComprobante; }
    public String getEstadoSunat() { return estadoSunat; }
    public void setEstadoSunat(String estadoSunat) { this.estadoSunat = estadoSunat; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
