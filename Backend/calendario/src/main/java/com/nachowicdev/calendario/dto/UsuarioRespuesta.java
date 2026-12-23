package com.nachowicdev.calendario.dto;

import java.time.OffsetDateTime;

public record UsuarioRespuesta(
        Long id,
        String nombre,
        String correo,
        OffsetDateTime fechaCreacion,
        boolean activo
) {}


