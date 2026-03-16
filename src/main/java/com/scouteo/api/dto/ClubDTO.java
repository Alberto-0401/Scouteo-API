package com.scouteo.api.dto;

import java.time.LocalDateTime;

public record ClubDTO(
        Long id,
        String nombre,
        String ciudad,
        String escudoUrl,
        String colorPrincipal,
        String colorSecundario,
        Boolean activo,
        LocalDateTime createdAt
) {}