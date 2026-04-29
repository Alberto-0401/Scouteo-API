package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.MotivoBaja;
import com.scouteo.api.entity.enums.PosicionJugador;
import com.scouteo.api.entity.enums.TipoConvocatoria;

public record ConvocatoriaDTO(
        Long id,
        Long partidoId,
        Long jugadorId,
        String jugadorNombre,
        String jugadorApellidos,
        Short jugadorDorsal,
        PosicionJugador jugadorPosicion,
        TipoConvocatoria tipo,
        MotivoBaja motivoBaja
) {}