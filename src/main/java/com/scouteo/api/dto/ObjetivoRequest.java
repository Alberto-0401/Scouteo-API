package com.scouteo.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ObjetivoRequest(
        Long equipoId,
        Long jugadorId,
        @NotBlank String descripcion,
        @NotNull LocalDate fechaInicio,
        LocalDate fechaLimite,
        String prioridad,
        String estado,
        Integer progresoPct,
        String observaciones
) {}