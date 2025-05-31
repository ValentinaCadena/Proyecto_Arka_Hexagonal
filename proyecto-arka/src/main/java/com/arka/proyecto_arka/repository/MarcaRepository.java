package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarcaRepository extends JpaRepository<Marca, Integer> {
    List<Marca> findAllByOrderByNombreAsc();
}
