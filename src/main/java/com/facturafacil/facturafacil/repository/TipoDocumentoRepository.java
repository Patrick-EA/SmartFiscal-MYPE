package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.TipoDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Long> {
    Optional<TipoDocumento> findByCodigo(String codigo);
}
