package com.scouteo.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record HistorialMedicoDTO(
        Long id,
        Long jugadorId,
        String jugadorNombre,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String tipo,
        String descripcion,
        Boolean bajaDeportiva,
        LocalDateTime createdAt
) {}