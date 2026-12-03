package com.facturafacil.facturafacil.model;
import jakarta.persistence.*;
import java.math.BigDecimal;

/** Entidad de dominio: TipoImpuesto. */
@Entity
@Table(name="sf_tipo_impuesto")
public class TipoImpuesto {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String nombre;
    @Column(precision=7,scale=4,nullable=false)
    private BigDecimal tasa;
    public TipoImpuesto() {}
    public TipoImpuesto(String nombre, BigDecimal tasa) {
        this.nombre = nombre;
        this.tasa = tasa;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getTasa() { return tasa; }
    public void setTasa(BigDecimal tasa) { this.tasa = tasa; }
}
