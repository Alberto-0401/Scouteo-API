package com.scouteo.api.dto;

public record ClubUpdateRequest(
        String nombre,
        String ciudad,
        String escudoUrl,
        String colorPrincipal,
        String colorSecundario,
        Boolean activo
) {}