package com.scouteo.api.dto;

public record LoginResponse(
        String token,
        String rol,
        String nombre,
        String apellidos,
        Long clubId,
        Long equipoId,
        Long usuarioId,
        Long jugadorId
) {}