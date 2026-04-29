package com.scouteo.api.service;

import com.scouteo.api.dto.HistorialMedicoDTO;
import com.scouteo.api.dto.HistorialMedicoRequest;
import com.scouteo.api.entity.HistorialMedico;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.repository.HistorialMedicoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HistorialMedicoService {

    private final HistorialMedicoRepository historialRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<HistorialMedicoDTO> findByJugador(Long jugadorId) {
        Long clubId = securityUtils.getCurrentClubId();
        jugadorRepository.findByIdAndEquipoClubId(jugadorId, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + jugadorId));
        return historialRepository.findByJugadorIdOrderByFechaLesionDesc(jugadorId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public HistorialMedicoDTO create(HistorialMedicoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));

        HistorialMedico historial = new HistorialMedico();
        historial.setJugador(jugador);
        historial.setTipoLesion(request.tipoLesion());
        historial.setZonaAfectada(request.zonaAfectada());
        historial.setFechaLesion(request.fechaLesion());
        historial.setFechaRecuperacionEst(request.fechaRecuperacionEst());
        historial.setFechaAlta(request.fechaAlta());
        historial.setObservaciones(request.observaciones());

        return toDTO(historialRepository.save(historial));
    }

    @Transactional
    public HistorialMedicoDTO update(Long id, HistorialMedicoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        HistorialMedico historial = historialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Historial no encontrado: " + id));
        if (!historial.getJugador().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Historial no encontrado: " + id);
        }

        if (request.tipoLesion() != null) historial.setTipoLesion(request.tipoLesion());
        if (request.zonaAfectada() != null) historial.setZonaAfectada(request.zonaAfectada());
        if (request.fechaLesion() != null) historial.setFechaLesion(request.fechaLesion());
        if (request.fechaRecuperacionEst() != null) historial.setFechaRecuperacionEst(request.fechaRecuperacionEst());
        if (request.fechaAlta() != null) historial.setFechaAlta(request.fechaAlta());
        if (request.observaciones() != null) historial.setObservaciones(request.observaciones());

        return toDTO(historialRepository.save(historial));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        HistorialMedico historial = historialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Historial no encontrado: " + id));
        if (!historial.getJugador().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Historial no encontrado: " + id);
        }
        historialRepository.delete(historial);
    }

    private HistorialMedicoDTO toDTO(HistorialMedico h) {
        return new HistorialMedicoDTO(
                h.getId(),
                h.getJugador().getId(),
                h.getJugador().getNombre() + " " + (h.getJugador().getApellidos() != null ? h.getJugador().getApellidos() : ""),
                h.getTipoLesion(),
                h.getZonaAfectada(),
                h.getFechaLesion(),
                h.getFechaRecuperacionEst(),
                h.getFechaAlta(),
                h.getDiasFuera(),
                h.getObservaciones(),
                h.getCreatedAt()
        );
    }
}