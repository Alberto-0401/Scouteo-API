package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.PosicionJugador;

public record JugadorEstadisticasDTO(
    Long jugadorId,
    String nombre,
    String apellidos,
    PosicionJugador posicion,
    Short dorsal,
    Long partidosJugados,
    Long minutosTotales,
    Long goles,
    Long asistencias,
    Long amarillas,
    Long rojas,
    Long paradas,
    Long golesEncajados,
    Long porteriasCero,
    Double valoracionMedia
) {}
