package com.scouteo.api.dto;

public record ConfiguracionUpdateRequest(
        String nombreClub,
        String localidad,
        String presidente,
        String email,
        String telefono,
        String temporadaActual,
        String escudo
) {}