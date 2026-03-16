package com.scouteo.api.service;

import com.scouteo.api.dto.ObjetivoDTO;
import com.scouteo.api.dto.ObjetivoRequest;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Objetivo;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.EquipoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.ObjetivoRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ObjetivoService {

    private final ObjetivoRepository objetivoRepository;
    private final ClubRepository clubRepository;
    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<ObjetivoDTO> findAll() {
        Long clubId = securityUtils.getCurrentClubId();
        return objetivoRepository.findByClubIdOrderByFechaFinAsc(clubId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public ObjetivoDTO create(ObjetivoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + clubId));

        Objetivo objetivo = new Objetivo();
        objetivo.setClub(club);
        objetivo.setTitulo(request.titulo());
        objetivo.setDescripcion(request.descripcion());
        objetivo.setFechaInicio(request.fechaInicio());
        objetivo.setFechaFin(request.fechaFin());
        objetivo.setEstado(request.estado() != null ? request.estado() : "pendiente");

        if (request.equipoId() != null) {
            Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));
            objetivo.setEquipo(equipo);
        }
        if (request.jugadorId() != null) {
            Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));
            objetivo.setJugador(jugador);
        }

        return toDTO(objetivoRepository.save(objetivo));
    }

    @Transactional
    public ObjetivoDTO update(Long id, ObjetivoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Objetivo objetivo = objetivoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Objetivo no encontrado: " + id));
        if (!objetivo.getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Objetivo no encontrado: " + id);
        }

        if (request.titulo() != null) objetivo.setTitulo(request.titulo());
        if (request.descripcion() != null) objetivo.setDescripcion(request.descripcion());
        if (request.fechaInicio() != null) objetivo.setFechaInicio(request.fechaInicio());
        if (request.fechaFin() != null) objetivo.setFechaFin(request.fechaFin());
        if (request.estado() != null) objetivo.setEstado(request.estado());

        return toDTO(objetivoRepository.save(objetivo));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Objetivo objetivo = objetivoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Objetivo no encontrado: " + id));
        if (!objetivo.getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Objetivo no encontrado: " + id);
        }
        objetivoRepository.delete(objetivo);
    }

    private ObjetivoDTO toDTO(Objetivo o) {
        return new ObjetivoDTO(
                o.getId(),
                o.getClub().getId(),
                o.getEquipo() != null ? o.getEquipo().getId() : null,
                o.getEquipo() != null ? o.getEquipo().getNombre() : null,
                o.getJugador() != null ? o.getJugador().getId() : null,
                o.getJugador() != null ? o.getJugador().getNombre() + " " + (o.getJugador().getApellidos() != null ? o.getJugador().getApellidos() : "") : null,
                o.getTitulo(),
                o.getDescripcion(),
                o.getFechaInicio(),
                o.getFechaFin(),
                o.getEstado(),
                o.getCreatedAt()
        );
    }
}