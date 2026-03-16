package com.scouteo.api.service;

import com.scouteo.api.dto.EventoPartidoDTO;
import com.scouteo.api.dto.EventoPartidoRequest;
import com.scouteo.api.entity.EventoPartido;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Partido;
import com.scouteo.api.repository.EventoPartidoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.PartidoRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoPartidoService {

    private final EventoPartidoRepository eventoRepository;
    private final PartidoRepository partidoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<EventoPartidoDTO> findByPartido(Long partidoId) {
        Long clubId = securityUtils.getCurrentClubId();
        partidoRepository.findByIdAndEquipoClubId(partidoId, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + partidoId));
        return eventoRepository.findByPartidoIdOrderByMinutoAsc(partidoId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public EventoPartidoDTO create(EventoPartidoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(request.partidoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + request.partidoId()));

        EventoPartido evento = new EventoPartido();
        evento.setPartido(partido);
        evento.setMinuto(request.minuto());
        evento.setTipo(request.tipo());
        evento.setDescripcion(request.descripcion());

        if (request.jugadorId() != null) {
            Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));
            evento.setJugador(jugador);
        }
        if (request.jugador2Id() != null) {
            Jugador jugador2 = jugadorRepository.findByIdAndEquipoClubId(request.jugador2Id(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Jugador2 no encontrado: " + request.jugador2Id()));
            evento.setJugador2(jugador2);
        }

        return toDTO(eventoRepository.save(evento));
    }

    @Transactional
    public EventoPartidoDTO update(Long id, EventoPartidoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        EventoPartido evento = eventoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento no encontrado: " + id));
        if (!evento.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Evento no encontrado: " + id);
        }

        if (request.minuto() != null) evento.setMinuto(request.minuto());
        if (request.tipo() != null) evento.setTipo(request.tipo());
        if (request.descripcion() != null) evento.setDescripcion(request.descripcion());

        return toDTO(eventoRepository.save(evento));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        EventoPartido evento = eventoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento no encontrado: " + id));
        if (!evento.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Evento no encontrado: " + id);
        }
        eventoRepository.delete(evento);
    }

    private EventoPartidoDTO toDTO(EventoPartido e) {
        return new EventoPartidoDTO(
                e.getId(),
                e.getPartido().getId(),
                e.getMinuto(),
                e.getTipo(),
                e.getJugador() != null ? e.getJugador().getId() : null,
                e.getJugador() != null ? e.getJugador().getNombre() + " " + (e.getJugador().getApellidos() != null ? e.getJugador().getApellidos() : "") : null,
                e.getJugador2() != null ? e.getJugador2().getId() : null,
                e.getJugador2() != null ? e.getJugador2().getNombre() + " " + (e.getJugador2().getApellidos() != null ? e.getJugador2().getApellidos() : "") : null,
                e.getDescripcion()
        );
    }
}