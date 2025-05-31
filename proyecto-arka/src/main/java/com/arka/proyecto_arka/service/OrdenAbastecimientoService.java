package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.OrdenAbastecimiento;
import com.arka.proyecto_arka.repository.OrdenAbastecimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdenAbastecimientoService {
    private final OrdenAbastecimientoRepository ordenRepo;

    public List<OrdenAbastecimiento> listarTodas() {
        return ordenRepo.findAll();
    }

    public OrdenAbastecimiento buscarPorId(Integer id) {
        return ordenRepo.findById(id).orElse(null);
    }

    public OrdenAbastecimiento guardar(OrdenAbastecimiento orden) {
        return ordenRepo.save(orden);
    }

    public void eliminar(Integer id) {
        ordenRepo.deleteById(id);
    }
}

