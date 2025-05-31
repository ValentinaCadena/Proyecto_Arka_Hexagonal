package com.arka.proyecto_arka.controller;

import com.arka.proyecto_arka.model.OrdenAbastecimiento;
import com.arka.proyecto_arka.service.OrdenAbastecimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes-abastecimiento")
@RequiredArgsConstructor
public class OrdenAbastecimientoController {

    private final OrdenAbastecimientoService ordenService;

    @GetMapping
    public ResponseEntity<List<OrdenAbastecimiento>> getOrdenes() {
        return ResponseEntity.ok(ordenService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<OrdenAbastecimiento> crear(@Valid @RequestBody OrdenAbastecimiento orden) {
        return new ResponseEntity<>(ordenService.guardar(orden), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenAbastecimiento> getPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(ordenService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        ordenService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

