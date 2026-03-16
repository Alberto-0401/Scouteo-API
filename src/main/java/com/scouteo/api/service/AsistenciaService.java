package com.scouteo.api.service;

import com.scouteo.api.dto.AsistenciaDTO;
import com.scouteo.api.dto.AsistenciaRequest;
import com.scouteo.api.entity.AsistenciaEntrenamiento;
import com.scouteo.api.entity.Entrenamiento;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.repository.AsistenciaEntrenamientoRepository;
import com.scouteo.api.repository.EntrenamientoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AsistenciaService {

    private final AsistenciaEntrenamientoRepository asistenciaRepository;
    private final EntrenamientoRepository entrenamientoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<AsistenciaDTO> findByEntrenamiento(Long entrenamientoId) {
        Long clubId = securityUtils.getCurrentClubId();
        Entrenamiento entrenamiento = entrenamientoRepository.findById(entrenamientoId)
                .orElseThrow(() -> new EntityNotFoundException("Entrenamiento no encontrado: " + entrenamientoId));
        if (!entrenamiento.getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Entrenamiento no encontrado: " + entrenamientoId);
        }
        return asistenciaRepository.findByEntrenamientoId(entrenamientoId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public AsistenciaDTO create(AsistenciaRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Entrenamiento entrenamiento = entrenamientoRepository.findById(request.entrenamientoId())
                .orElseThrow(() -> new EntityNotFoundException("Entrenamiento no encontrado: " + request.entrenamientoId()));
        if (!entrenamiento.getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Entrenamiento no encontrado: " + request.entrenamientoId());
        }
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));

        AsistenciaEntrenamiento asistencia = new AsistenciaEntrenamiento();
        asistencia.setEntrenamiento(entrenamiento);
        asistencia.setJugador(jugador);
        asistencia.setAsistio(request.asistio());
        asistencia.setMotivoAusencia(request.motivoAusencia());

        return toDTO(asistenciaRepository.save(asistencia));
    }

    @Transactional
    public AsistenciaDTO update(Long id, AsistenciaRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        AsistenciaEntrenamiento asistencia = asistenciaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Asistencia no encontrada: " + id));
        if (!asistencia.getEntrenamiento().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Asistencia no encontrada: " + id);
        }

        asistencia.setAsistio(request.asistio());
        if (request.motivoAusencia() != null) asistencia.setMotivoAusencia(request.motivoAusencia());

        return toDTO(asistenciaRepository.save(asistencia));
    }

    private AsistenciaDTO toDTO(AsistenciaEntrenamiento a) {
        return new AsistenciaDTO(
                a.getId(),
                a.getEntrenamiento().getId(),
                a.getJugador().getId(),
                a.getJugador().getNombre(),
                a.getJugador().getApellidos(),
                a.getJugador().getDorsal(),
                a.getAsistio(),
                a.getMotivoAusencia()
        );
    }
}