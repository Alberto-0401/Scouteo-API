package com.scouteo.api.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AlineacionCreateRequest(
        @NotNull Long partidoId,
        @NotNull Long jugadorId,
        Short minutoEntrada,
        Short minutoSalida,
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