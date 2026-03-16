package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.RolUsuario;

import java.time.LocalDateTime;

public record UsuarioDTO(
        Long id,
        Long clubId,
        String email,
        RolUsuario rol,
        String nombre,
        String apellidos,
        String telefono,
        String fotoUrl,
        Boolean activo,
        LocalDateTime createdAt
) {}