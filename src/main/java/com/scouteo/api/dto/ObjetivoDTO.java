package com.scouteo.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ObjetivoDTO(
        Long id,
        Long equipoId,
        String equipoNombre,
        Long jugadorId,
        String jugadorNombre,
        String descripcion,
        LocalDate fechaInicio,
        LocalDate fechaLimite,
        String prioridad,
        String estado,
        Integer progresoPct,
        String observaciones,
        LocalDateTime createdAt
) {}