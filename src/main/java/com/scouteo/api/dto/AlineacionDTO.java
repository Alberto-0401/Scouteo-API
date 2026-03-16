package com.scouteo.api.dto;

import java.math.BigDecimal;

public record AlineacionDTO(
        Long id,
        Long partidoId,
        Long jugadorId,
        String jugadorNombre,
        String jugadorApellidos,
        Short dorsal,
        Short minutoEntrada,
        Short minutoSalida,
        Short minutosJugados,
        String posicionPartido,
        Short goles,
        Short asistencias,
        Short tarjetasAmarillas,
        Short tarjetasRojas,
        Short paradas,
        Short golesEncajados,
        Boolean porteriaCero,
        BigDecimal valoracion,
        String notaEntrenador
) {}