package com.scouteo.api.dto;

import java.time.LocalDateTime;

public record EntrenamientoDTO(
        Long id,
        Long equipoId,
        String equipoNombre,
        LocalDateTime fechaHora,
        Short duracionMin,
        String tipo,
        String intensidad,
        String objetivos,
        String observaciones,
        LocalDateTime createdAt
) {}
