package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: MotivoNotaCredito. */
@Entity
@Table(name = "sf_motivo_nota_credito")
public class MotivoNotaCredito {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private String descripcion;
    public MotivoNotaCredito() { }
    public MotivoNotaCredito(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
