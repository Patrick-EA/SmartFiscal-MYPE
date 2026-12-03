package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.Pago;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByComprobantePagoId(Long id);
}
