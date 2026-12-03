package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: ClienteReceptor. */
@Entity
@Table(name = "sf_cliente_receptor")
public class ClienteReceptor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private EmpresaEmisora empresaEmisora;
    @ManyToOne(optional=false)
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;
    private String razonSocial;
    private String direccion;
    private String email;
    public ClienteReceptor() { }
    public ClienteReceptor(EmpresaEmisora empresaEmisora, TipoDocumento tipoDocumento, String numeroDocumento, String razonSocial, String direccion, String email) {
        this.empresaEmisora = empresaEmisora;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.email = email;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EmpresaEmisora getEmpresaEmisora() { return empresaEmisora; }
    public void setEmpresaEmisora(EmpresaEmisora empresaEmisora) { this.empresaEmisora = empresaEmisora; }
    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
