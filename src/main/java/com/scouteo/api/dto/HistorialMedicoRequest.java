package com.scouteo.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record HistorialMedicoRequest(
        @NotNull Long jugadorId,
        @NotBlank String tipoLesion,
        String zonaAfectada,
        @NotNull LocalDate fechaLesion,
        LocalDate fechaRecuperacionEst,
        LocalDate fechaAlta,
        String observaciones
) {}
