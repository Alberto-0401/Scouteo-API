package com.scouteo.api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EntrenamientoRequest(
        @NotNull Long equipoId,
        @NotNull LocalDateTime fechaHora,
        Short duracionMin,
        String tipo,
        String intensidad,
        String objetivos,
        String observaciones
) {}
