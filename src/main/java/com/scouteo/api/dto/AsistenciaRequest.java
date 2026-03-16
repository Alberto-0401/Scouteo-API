package com.scouteo.api.dto;

import jakarta.validation.constraints.NotNull;

public record AsistenciaRequest(
        @NotNull Long entrenamientoId,
        @NotNull Long jugadorId,
        @NotNull Boolean asistio,
        String motivoAusencia
) {}