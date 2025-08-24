package com.arka.proyecto_arka.domain.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data // Lombok está bien, no acopla a un framework externo
public class Producto {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stockActual;
    private Integer stockMinimo;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private Marca marca; // También será un objeto de dominio puro
    private Categoria categoria; // También será un objeto de dominio puro
    private List<Pedido> pedidos;
    private List<Carrito> carritos;
}
