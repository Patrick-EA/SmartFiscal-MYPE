package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.TipoImpuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface TipoImpuestoRepository extends JpaRepository<TipoImpuesto, Long> {
    Optional<TipoImpuesto> findByNombre(String nombre);
}
