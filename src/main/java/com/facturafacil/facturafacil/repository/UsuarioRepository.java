package com.facturafacil.facturafacil.repository;
import com.facturafacil.facturafacil.model.Usuario;
import org.springframework.data.jpa.repository.*;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
