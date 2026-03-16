package com.scouteo.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ObjetivoDTO(
        Long id,
        Long clubId,
        Long equipoId,
        String equipoNombre,
        Long jugadorId,
        String jugadorNombre,
        String titulo,
        String descripcion,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String estado,
        LocalDateTime createdAt
) {}