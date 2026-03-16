package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.EstadoJugador;
import com.scouteo.api.entity.enums.PiernaDominante;
import com.scouteo.api.entity.enums.PosicionJugador;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record JugadorDTO(
        Long id,
        Long equipoId,
        String equipoNombre,
        Long clubId,
        Long usuarioId,
        String nombre,
        String apellidos,
        LocalDate fechaNacimiento,
        Short dorsal,
        PosicionJugador posicion,
        PiernaDominante piernaDominante,
        Short alturaCm,
        BigDecimal pesoKg,
        String fotoUrl,
        String contactoEmergencia,
        String telefonoEmergencia,
        LocalDate fechaAlta,
        EstadoJugador estado,
        String observaciones,
        LocalDateTime createdAt
) {}