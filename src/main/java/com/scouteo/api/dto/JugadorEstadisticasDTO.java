package com.scouteo.api.dto;

public record JugadorEstadisticasDTO(
    Long jugadorId,
    String nombre,
    String apellidos,
    String posicion,
    Integer dorsal,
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
