package com.arka.proyecto_arka.repository;

import com.arka.proyecto_arka.model.EstadoPedido;
import com.arka.proyecto_arka.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByClienteId(Integer clienteId);
    List<Pedido> findByEstado(EstadoPedido estado);
    List<Pedido> findByFechaBetween(LocalDateTime desde, LocalDateTime hasta);
}
