package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.Producto;
import org.springframework.data.jpa.repository.*;
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
