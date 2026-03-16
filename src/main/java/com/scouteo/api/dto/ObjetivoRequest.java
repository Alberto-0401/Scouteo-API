package com.scouteo.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ObjetivoRequest(
        Long equipoId,
        Long jugadorId,
        @NotBlank String titulo,
        String descripcion,
        @NotNull LocalDate fechaInicio,
        @NotNull LocalDate fechaFin,
        String estado
) {}