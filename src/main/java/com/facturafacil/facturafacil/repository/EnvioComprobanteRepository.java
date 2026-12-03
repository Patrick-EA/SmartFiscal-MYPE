package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.EnvioComprobante;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface EnvioComprobanteRepository extends JpaRepository<EnvioComprobante, Long> {
    List<EnvioComprobante> findByComprobantePagoId(Long id);
}
