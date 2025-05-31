package com.arka.proyecto_arka.service;

import com.arka.proyecto_arka.model.Usuario;
import com.arka.proyecto_arka.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepo;

    public List<Usuario> listarTodos() {
        return usuarioRepo.findAll();
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepo.findById(id).orElse(null);
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepo.save(usuario);
    }

    public Usuario actualizar(Integer id, Usuario nuevo) {
        Usuario actual = buscarPorId(id);
        if (actual != null) {
            actual.setNombreUsuario(nuevo.getNombreUsuario());
            actual.setContrasenaHash(nuevo.getContrasenaHash());
            actual.setRol(nuevo.getRol());
            return usuarioRepo.save(actual);
        }
        return null;
    }

    public void eliminar(Integer id) {
        usuarioRepo.deleteById(id);
    }

    public List<Usuario> buscarPorNombre(String nombre) {
        return usuarioRepo.findByNombreUsuarioContainingIgnoreCase(nombre);
    }

    public List<Usuario> ordenarAlfabeticamente() {
        return usuarioRepo.findAllByOrderByNombreUsuarioAsc();
    }
}
