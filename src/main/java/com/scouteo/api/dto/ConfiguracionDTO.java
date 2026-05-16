package com.scouteo.api.dto;

public record ConfiguracionDTO(
        Long idConfig,
        Long clubId,
        String nombreClub,
        String localidad,
        String presidente,
        String email,
        String telefono,
        String temporadaActual,
        byte[] escudo
) {}