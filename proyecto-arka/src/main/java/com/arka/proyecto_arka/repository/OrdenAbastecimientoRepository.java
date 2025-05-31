package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.EstadoAbastecimiento;
import com.arka.proyecto_arka.model.OrdenAbastecimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenAbastecimientoRepository extends JpaRepository<OrdenAbastecimiento, Integer> {
    List<OrdenAbastecimiento> findByEstado(EstadoAbastecimiento estado);
    List<OrdenAbastecimiento> findByProductoId(Integer productoId);
}

