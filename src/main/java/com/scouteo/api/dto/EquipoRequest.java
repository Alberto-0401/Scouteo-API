package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.CategoriaEquipo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipoRequest(
        @NotBlank String nombre,
        @NotNull CategoriaEquipo categoria,
        String temporada,
        String campo,
        String escudoUrl
) {}