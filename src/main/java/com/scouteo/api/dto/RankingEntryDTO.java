package com.scouteo.api.dto;

public record RankingEntryDTO(
        Long jugadorId,
        String nombre,
        String apellidos,
        Short dorsal,
        String posicion,
        String equipoNombre,
        Long total
) {}