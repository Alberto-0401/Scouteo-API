package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.CategoriaEquipo;

import java.time.LocalDateTime;

public record EquipoDTO(
        Long id,
        Long clubId,
        String nombre,
        CategoriaEquipo categoria,
        String temporada,
        String campo,
        String escudoUrl,
        Boolean activo,
        LocalDateTime createdAt
) {}