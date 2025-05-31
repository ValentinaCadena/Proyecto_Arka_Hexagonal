package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
    List<Cliente> findAllByOrderByNombreAsc();
    Cliente findByCorreo(String correo);
}
