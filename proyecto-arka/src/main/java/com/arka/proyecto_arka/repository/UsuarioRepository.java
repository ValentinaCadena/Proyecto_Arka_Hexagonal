package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    List<Usuario> findByNombreUsuarioContainingIgnoreCase(String nombre);
    List<Usuario> findAllByOrderByNombreUsuarioAsc();
}
