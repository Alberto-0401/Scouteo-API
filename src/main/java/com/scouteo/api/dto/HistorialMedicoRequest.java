package com.scouteo.api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record HistorialMedicoRequest(
        @NotNull Long jugadorId,
        @NotNull LocalDate fechaInicio,
        LocalDate fechaFin,
        String tipo,
        String descripcion,
        Boolean bajaDeportiva
) {}