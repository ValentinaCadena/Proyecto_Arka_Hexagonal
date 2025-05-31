package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Integer> {
    List<Carrito> findByClienteId(Integer clienteId);
    List<Carrito> findByNotificadoFalse();
}
