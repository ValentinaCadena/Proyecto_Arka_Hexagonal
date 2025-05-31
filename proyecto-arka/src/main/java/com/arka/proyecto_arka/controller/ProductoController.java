package com.arka.proyecto_arka.controller;

import com.arka.proyecto_arka.model.Producto;
import com.arka.proyecto_arka.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<Producto>> getProductos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        return new ResponseEntity<>(productoService.guardar(producto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Integer id, @RequestBody Producto producto) {
        return ResponseEntity.ok(productoService.actualizar(id, producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Producto>> buscar(@RequestParam String termino) {
        return ResponseEntity.ok(productoService.buscarPorTermino(termino));
    }

    @GetMapping("/ordenar")
    public ResponseEntity<List<Producto>> ordenar() {
        return ResponseEntity.ok(productoService.ordenarAlfabeticamente());
    }

    @GetMapping("/rango")
    public ResponseEntity<List<Producto>> buscarRango(@RequestParam Double min, @RequestParam Double max) {
        return ResponseEntity.ok(productoService.buscarPorRango(min, max));
    }
}
