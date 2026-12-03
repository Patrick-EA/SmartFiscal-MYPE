package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.RespuestaSunat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface RespuestaSunatRepository extends JpaRepository<RespuestaSunat, Long> {
    Optional<RespuestaSunat> findByEnvioComprobante_ComprobantePago_Id(Long id);
}
