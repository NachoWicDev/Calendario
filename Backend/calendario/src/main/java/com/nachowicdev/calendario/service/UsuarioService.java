package com.nachowicdev.calendario.service;

import com.nachowicdev.calendario.entity.Usuario;
import com.nachowicdev.calendario.exception.UsuarioNoEncontradoException;
import com.nachowicdev.calendario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() ->
                    new UsuarioNoEncontradoException("No existe un usuario con ese correo."));
    }
}
