package com.scouteo.api.dto;

public record AsistenciaDTO(
        Long id,
        Long entrenamientoId,
        Long jugadorId,
        String jugadorNombre,
        String jugadorApellidos,
        Short dorsal,
        Boolean asistio,
        String motivoAusencia
) {}