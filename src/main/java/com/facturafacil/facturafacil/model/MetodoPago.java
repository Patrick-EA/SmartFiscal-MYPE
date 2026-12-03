package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
/** Entidad de dominio: MetodoPago. */
@Entity
@Table(name = "sf_metodo_pago")
public class MetodoPago {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    public MetodoPago() { }
    public MetodoPago(String nombre) {
        this.nombre = nombre;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
