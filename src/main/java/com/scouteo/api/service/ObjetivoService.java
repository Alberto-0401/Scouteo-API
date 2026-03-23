package com.scouteo.api.service;

import com.scouteo.api.dto.ObjetivoDTO;
import com.scouteo.api.dto.ObjetivoRequest;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Objetivo;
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
    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<ObjetivoDTO> findAll() {
        Long clubId = securityUtils.getCurrentClubId();
        List<Objetivo> porEquipo  = objetivoRepository.findByEquipoClubId(clubId);
        List<Objetivo> porJugador = objetivoRepository.findByJugadorEquipoClubId(clubId);
        return java.util.stream.Stream.concat(porEquipo.stream(), porJugador.stream())
                .sorted(java.util.Comparator.comparing(
                    Objetivo::getFechaLimite,
                    java.util.Comparator.nullsLast(java.util.Comparator.naturalOrder())))
                .map(this::toDTO)
                .toList();
    }

    @Transactional
    public ObjetivoDTO create(ObjetivoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();

        Objetivo objetivo = new Objetivo();
        objetivo.setDescripcion(request.descripcion());
        objetivo.setFechaInicio(request.fechaInicio());
        objetivo.setFechaLimite(request.fechaLimite());
        objetivo.setPrioridad(request.prioridad() != null ? request.prioridad() : "media");
        objetivo.setEstado(request.estado() != null ? request.estado() : "pendiente");
        objetivo.setProgresoPct(request.progresoPct() != null ? request.progresoPct() : 0);
        objetivo.setObservaciones(request.observaciones());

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

        // Verificar pertenencia al club
        boolean perteneceAlClub = (objetivo.getEquipo() != null && objetivo.getEquipo().getClub().getId().equals(clubId))
                || (objetivo.getJugador() != null && objetivo.getJugador().getEquipo().getClub().getId().equals(clubId));
        if (!perteneceAlClub) {
            throw new EntityNotFoundException("Objetivo no encontrado: " + id);
        }

        if (request.descripcion() != null) objetivo.setDescripcion(request.descripcion());
        if (request.fechaInicio() != null) objetivo.setFechaInicio(request.fechaInicio());
        if (request.fechaLimite() != null) objetivo.setFechaLimite(request.fechaLimite());
        if (request.prioridad() != null) objetivo.setPrioridad(request.prioridad());
        if (request.estado() != null) objetivo.setEstado(request.estado());
        if (request.progresoPct() != null) objetivo.setProgresoPct(request.progresoPct());
        if (request.observaciones() != null) objetivo.setObservaciones(request.observaciones());

        return toDTO(objetivoRepository.save(objetivo));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Objetivo objetivo = objetivoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Objetivo no encontrado: " + id));

        boolean perteneceAlClub = (objetivo.getEquipo() != null && objetivo.getEquipo().getClub().getId().equals(clubId))
                || (objetivo.getJugador() != null && objetivo.getJugador().getEquipo().getClub().getId().equals(clubId));
        if (!perteneceAlClub) {
            throw new EntityNotFoundException("Objetivo no encontrado: " + id);
        }
        objetivoRepository.delete(objetivo);
    }

    private ObjetivoDTO toDTO(Objetivo o) {
        return new ObjetivoDTO(
                o.getId(),
                o.getEquipo() != null ? o.getEquipo().getId() : null,
                o.getEquipo() != null ? o.getEquipo().getNombre() : null,
                o.getJugador() != null ? o.getJugador().getId() : null,
                o.getJugador() != null ? o.getJugador().getNombre() + " " + (o.getJugador().getApellidos() != null ? o.getJugador().getApellidos() : "") : null,
                o.getDescripcion(),
                o.getFechaInicio(),
                o.getFechaLimite(),
                o.getPrioridad(),
                o.getEstado(),
                o.getProgresoPct(),
                o.getObservaciones(),
                o.getCreatedAt()
        );
    }
}