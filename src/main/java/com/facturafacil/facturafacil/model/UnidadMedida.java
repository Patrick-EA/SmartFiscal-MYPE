package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: UnidadMedida. */
@Entity
@Table(name = "sf_unidad_medida")
public class UnidadMedida {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private String nombre;
    public UnidadMedida() { }
    public UnidadMedida(String codigo, String nombre) {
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
