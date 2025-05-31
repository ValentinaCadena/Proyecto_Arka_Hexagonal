package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Pedido;
import com.arka.proyecto_arka.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepo;

    public List<Pedido> listarTodos() {
        return pedidoRepo.findAll();
    }

    public Pedido buscarPorId(Integer id) {
        return pedidoRepo.findById(id).orElse(null);
    }

    public Pedido guardar(Pedido pedido) {
        return pedidoRepo.save(pedido);
    }

    public void eliminar(Integer id) {
        pedidoRepo.deleteById(id);
    }
}

