package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.NotaCredito;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface NotaCreditoRepository extends JpaRepository<NotaCredito, Long> {
    List<NotaCredito> findByComprobantePagoId(Long id);
}
