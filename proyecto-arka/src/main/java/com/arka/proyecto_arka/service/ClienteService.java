package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Cliente;
import com.arka.proyecto_arka.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepo;

    public List<Cliente> listarTodos() {
        return clienteRepo.findAll();
    }

    public Cliente buscarPorId(Integer id) {
        return clienteRepo.findById(id).orElse(null);
    }

    public Cliente guardar(Cliente cliente) {
        return clienteRepo.save(cliente);
    }

    public Cliente actualizar(Integer id, Cliente nuevo) {
        Cliente actual = buscarPorId(id);
        if (actual != null) {
            actual.setNombre(nuevo.getNombre());
            actual.setCorreo(nuevo.getCorreo());
            actual.setCelular(nuevo.getCelular());
            actual.setDireccion(nuevo.getDireccion());
            actual.setPais(nuevo.getPais());
            return clienteRepo.save(actual);
        }
        return null;
    }

    public void eliminar(Integer id) {
        clienteRepo.deleteById(id);
    }

    public List<Cliente> buscarPorNombre(String nombre) {
        return clienteRepo.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Cliente> ordenarAlfabeticamente() {
        return clienteRepo.findAllByOrderByNombreAsc();
    }
}
