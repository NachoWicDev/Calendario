package com.nachowicdev.calendario.controller;

import com.nachowicdev.calendario.entity.Usuario;
import com.nachowicdev.calendario.exception.UsuarioNoEncontradoException;
import com.nachowicdev.calendario.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService usuarioService;

    @Test
    @WithMockUser
    void buscarPorCorreo_deberiaRetornarUsuario() throws Exception {
        Usuario usuario = new Usuario(
                "Nacho",
                "nacho@example.com",
                "hash-falso-para-pruebas"
        );
        when(usuarioService.buscarPorCorreo("nacho@example.com")).thenReturn(usuario);
        mockMvc.perform(get("/api/usuarios/{correo}", "nacho@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Nacho"))
                .andExpect(jsonPath("$.correo").value("nacho@example.com"))
                .andExpect(jsonPath("$.activo").value(true))
                .andExpect(jsonPath("$.passwordHash").doesNotExist());
        verify(usuarioService).buscarPorCorreo("nacho@example.com");
    }

    @Test
    @WithMockUser
    void buscarPorCorreo_usuarioInexistente_deberiaRetornar404() throws Exception {
        when(usuarioService.buscarPorCorreo("fantasma@example.com"))
                .thenThrow(new UsuarioNoEncontradoException("No existe un usuario con ese correo."));
        mockMvc.perform(get("/api/usuarios/{correo}", "fantasma@example.com"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("No existe un usuario con ese correo."));
        verify(usuarioService).buscarPorCorreo("fantasma@example.com");
    }
}