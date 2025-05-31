package com.arka.proyecto_arka.controller;

import com.arka.proyecto_arka.model.Carrito;
import com.arka.proyecto_arka.service.CarritoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;

    @GetMapping
    public ResponseEntity<List<Carrito>> getCarritos() {
        return ResponseEntity.ok(carritoService.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Carrito> crear(@Valid @RequestBody Carrito carrito) {
        return new ResponseEntity<>(carritoService.guardar(carrito), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carrito> getPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(carritoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        carritoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}