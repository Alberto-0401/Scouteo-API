package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.SuperficiePartido;
import com.scouteo.api.entity.enums.TipoPartido;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record PartidoCreateRequest(
        @NotNull Long equipoId,
        @NotNull LocalDateTime fechaHora,
        @NotBlank String rival,
        @NotNull TipoPartido tipo,
        String campo,
        SuperficiePartido superficie,
        String competicion,
        String temporada,
        String formacion,
        Short golesFavor,
        Short golesContra,
        Short posesionPct,
        Short tirosTotales,
        Short tirosAPuerta,
        Short corners,
        Short faltas,
        String notas
) {}