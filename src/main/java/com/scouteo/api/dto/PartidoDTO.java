package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.ResultadoPartido;
import com.scouteo.api.entity.enums.SuperficiePartido;
import com.scouteo.api.entity.enums.TipoPartido;

import java.time.LocalDateTime;

public record PartidoDTO(
        Long id,
        Long equipoId,
        String equipoNombre,
        LocalDateTime fechaHora,
        String rival,
        TipoPartido tipo,
        String campo,
        SuperficiePartido superficie,
        String competicion,
        String temporada,
        String formacion,
        Short golesFavor,
        Short golesContra,
        ResultadoPartido resultado,
        Short posesionPct,
        Short tirosTotales,
        Short tirosAPuerta,
        Short corners,
        Short faltas,
        String notas,
        LocalDateTime createdAt
) {}