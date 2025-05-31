package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByNombreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(String nombre, String descripcion);
    List<Producto> findAllByOrderByNombreAsc();
    List<Producto> findByPrecioBetween(Double precioMin, Double precioMax);
}
