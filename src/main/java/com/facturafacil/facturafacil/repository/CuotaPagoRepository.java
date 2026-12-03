package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.CuotaPago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CuotaPagoRepository extends JpaRepository<CuotaPago, Long> {
    List<CuotaPago> findByComprobantePagoIdOrderByNumeroCuotaAsc(Long id);
}
