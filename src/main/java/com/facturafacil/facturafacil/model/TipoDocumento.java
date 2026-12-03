package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;

/** Entidad de dominio: TipoDocumento. */
@Entity
@Table(name="sf_tipo_documento")
public class TipoDocumento {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String codigo;
    private String nombre;
    public TipoDocumento() {}
    public TipoDocumento(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
