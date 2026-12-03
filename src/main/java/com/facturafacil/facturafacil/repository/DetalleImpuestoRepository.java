package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.DetalleImpuesto;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface DetalleImpuestoRepository extends JpaRepository<DetalleImpuesto, Long> {
    List<DetalleImpuesto> findByComprobantePagoId(Long id);
}
