package com.scouteo.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record HistorialMedicoDTO(
        Long id,
        Long jugadorId,
        String jugadorNombre,
        String tipoLesion,
        String zonaAfectada,
        LocalDate fechaLesion,
        LocalDate fechaRecuperacionEst,
        LocalDate fechaAlta,
        Short diasFuera,
        String observaciones,
        LocalDateTime createdAt
) {}
