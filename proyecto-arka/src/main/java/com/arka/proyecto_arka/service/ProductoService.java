package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Producto;
import com.arka.proyecto_arka.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepo;

    public List<Producto> listarTodos() {
        return productoRepo.findAll();
    }

    public Producto buscarPorId(Integer id) {
        return productoRepo.findById(id).orElse(null);
    }

    public Producto guardar(Producto producto) {
        return productoRepo.save(producto);
    }

    public Producto actualizar(Integer id, Producto nuevo) {
        Producto actual = buscarPorId(id);
        if (actual != null) {
            actual.setNombre(nuevo.getNombre());
            actual.setDescripcion(nuevo.getDescripcion());
            actual.setPrecio(nuevo.getPrecio());
            actual.setStockActual(nuevo.getStockActual());
            actual.setStockMinimo(nuevo.getStockMinimo());
            actual.setMarca(nuevo.getMarca());
            actual.setCategoria(nuevo.getCategoria());
            return productoRepo.save(actual);
        }
        return null;
    }

    public void eliminar(Integer id) {
        productoRepo.deleteById(id);
    }

    public List<Producto> buscarPorTermino(String termino) {
        return productoRepo.findByNombreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(termino, termino);
    }

    public List<Producto> ordenarAlfabeticamente() {
        return productoRepo.findAllByOrderByNombreAsc();
    }

    public List<Producto> buscarPorRango(Double min, Double max) {
        return productoRepo.findByPrecioBetween(min, max);
    }
}
