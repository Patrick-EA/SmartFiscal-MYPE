package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.ComprobantePago;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface ComprobantePagoRepository extends JpaRepository<ComprobantePago, Long> {
    List<ComprobantePago> findByEmpresaEmisoraId(Long id);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from ComprobantePago c where c.id = :id")
    Optional<ComprobantePago> bloquear(@Param("id") Long id);
}
