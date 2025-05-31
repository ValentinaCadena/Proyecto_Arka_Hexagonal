package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Carrito;
import com.arka.proyecto_arka.repository.CarritoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarritoService {
    private final CarritoRepository carritoRepo;

    public List<Carrito> listarTodos() {
        return carritoRepo.findAll();
    }

    public Carrito buscarPorId(Integer id) {
        return carritoRepo.findById(id).orElse(null);
    }

    public Carrito guardar(Carrito carrito) {
        return carritoRepo.save(carrito);
    }

    public void eliminar(Integer id) {
        carritoRepo.deleteById(id);
    }
}
