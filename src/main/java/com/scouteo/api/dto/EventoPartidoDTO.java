package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.TipoEvento;

public record EventoPartidoDTO(
        Long id,
        Long partidoId,
        Short minuto,
        TipoEvento tipo,
        Long jugadorId,
        String jugadorNombre,
        Long jugador2Id,
        String jugador2Nombre,
        String descripcion
) {}