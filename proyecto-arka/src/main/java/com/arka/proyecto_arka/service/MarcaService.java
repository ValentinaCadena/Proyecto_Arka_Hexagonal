package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Marca;
import com.arka.proyecto_arka.repository.MarcaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaService {
    private final MarcaRepository marcaRepo;

    public List<Marca> listarTodas() {
        return marcaRepo.findAll();
    }

    public Marca buscarPorId(Integer id) {
        return marcaRepo.findById(id).orElse(null);
    }

    public Marca guardar(Marca marca) {
        return marcaRepo.save(marca);
    }

    public void eliminar(Integer id) {
        marcaRepo.deleteById(id);
    }
}

