package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.TipoEvento;
import jakarta.validation.constraints.NotNull;

public record EventoPartidoRequest(
        @NotNull Long partidoId,
        Short minuto,
        @NotNull TipoEvento tipo,
        Long jugadorId,
        Long jugador2Id,
        String descripcion
) {}