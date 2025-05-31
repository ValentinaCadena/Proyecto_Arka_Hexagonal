package com.arka.proyecto_arka.controller;

import com.arka.proyecto_arka.model.Marca;
import com.arka.proyecto_arka.service.MarcaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
@RequiredArgsConstructor
public class MarcaController {

    private final MarcaService marcaService;

    @GetMapping
    public ResponseEntity<List<Marca>> getMarcas() {
        return ResponseEntity.ok(marcaService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<Marca> crear(@Valid @RequestBody Marca marca) {
        return new ResponseEntity<>(marcaService.guardar(marca), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marca> getPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(marcaService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        marcaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}