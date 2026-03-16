package com.scouteo.api.dto;

public record UsuarioUpdateRequest(
        String nombre,
        String apellidos,
        String telefono,
        String fotoUrl,
        String password
) {}