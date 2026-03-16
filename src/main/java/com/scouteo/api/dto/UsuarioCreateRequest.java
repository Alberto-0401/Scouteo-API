package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.RolUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioCreateRequest(
        @NotBlank @Email String email,
        @NotBlank String password,
        @NotNull RolUsuario rol,
        @NotBlank String nombre,
        String apellidos,
        String telefono,
        String fotoUrl
) {}