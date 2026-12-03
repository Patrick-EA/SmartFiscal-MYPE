package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: EmpresaEmisora. */
@Entity
@Table(name = "sf_empresa_emisora")
public class EmpresaEmisora {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ruc;
    private String razonSocial;
    private String direccionFiscal;
    private String estadoSunat;
    public EmpresaEmisora() { }
    public EmpresaEmisora(String ruc, String razonSocial, String direccionFiscal, String estadoSunat) {
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.direccionFiscal = direccionFiscal;
        this.estadoSunat = estadoSunat;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getDireccionFiscal() { return direccionFiscal; }
    public void setDireccionFiscal(String direccionFiscal) { this.direccionFiscal = direccionFiscal; }
    public String getEstadoSunat() { return estadoSunat; }
    public void setEstadoSunat(String estadoSunat) { this.estadoSunat = estadoSunat; }
}
