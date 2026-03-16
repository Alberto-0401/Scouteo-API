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
        return historialRepository.findByJugadorIdOrderByFechaInicioDesc(jugadorId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public HistorialMedicoDTO create(HistorialMedicoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));

        HistorialMedico historial = new HistorialMedico();
        historial.setJugador(jugador);
        historial.setFechaInicio(request.fechaInicio());
        historial.setFechaFin(request.fechaFin());
        historial.setTipo(request.tipo());
        historial.setDescripcion(request.descripcion());
        historial.setBajaDeportiva(request.bajaDeportiva() != null ? request.bajaDeportiva() : false);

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

        if (request.fechaInicio() != null) historial.setFechaInicio(request.fechaInicio());
        if (request.fechaFin() != null) historial.setFechaFin(request.fechaFin());
        if (request.tipo() != null) historial.setTipo(request.tipo());
        if (request.descripcion() != null) historial.setDescripcion(request.descripcion());
        if (request.bajaDeportiva() != null) historial.setBajaDeportiva(request.bajaDeportiva());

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
                h.getFechaInicio(),
                h.getFechaFin(),
                h.getTipo(),
                h.getDescripcion(),
                h.getBajaDeportiva(),
                h.getCreatedAt()
        );
    }
}