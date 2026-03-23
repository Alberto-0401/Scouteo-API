package com.scouteo.api.dto;

import jakarta.validation.constraints.NotNull;

public record AsistenciaRequest(
        @NotNull Long entrenamientoId,
        @NotNull Long jugadorId,
        @NotNull String estado,
        String motivo
) {}
