package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Categoria;
import com.arka.proyecto_arka.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepo;

    public List<Categoria> listarTodas() {
        return categoriaRepo.findAll();
    }

    public Categoria buscarPorId(Integer id) {
        return categoriaRepo.findById(id).orElse(null);
    }

    public Categoria guardar(Categoria categoria) {
        return categoriaRepo.save(categoria);
    }

    public void eliminar(Integer id) {
        categoriaRepo.deleteById(id);
    }
}
