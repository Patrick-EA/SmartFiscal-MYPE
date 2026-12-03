package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.SerieComprobante;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface SerieComprobanteRepository extends JpaRepository<SerieComprobante, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from SerieComprobante s where s.id = :id")
    Optional<SerieComprobante> bloquear(@Param("id") Long id);
}
