package com.nachowicdev.calendario.controller;

import com.nachowicdev.calendario.dto.UsuarioRespuesta;
import com.nachowicdev.calendario.entity.Usuario;
import com.nachowicdev.calendario.service.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/usuarios")
@RestController
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{correo}")
    public UsuarioRespuesta buscarPorCorreo(@PathVariable String correo) {
        Usuario usuario = usuarioService.buscarPorCorreo(correo);

        return new UsuarioRespuesta(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getFechaCreacion(),
                usuario.isActivo()
        );
    }
}
