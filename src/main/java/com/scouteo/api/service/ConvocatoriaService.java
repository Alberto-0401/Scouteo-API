package com.scouteo.api.service;

import com.scouteo.api.dto.ConvocatoriaDTO;
import com.scouteo.api.dto.ConvocatoriaRequest;
import com.scouteo.api.entity.Convocatoria;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Partido;
import com.scouteo.api.repository.ConvocatoriaRepository;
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
public class ConvocatoriaService {

    private final ConvocatoriaRepository convocatoriaRepository;
    private final PartidoRepository partidoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<ConvocatoriaDTO> findByPartido(Long partidoId) {
        Long clubId = securityUtils.getCurrentClubId();
        partidoRepository.findByIdAndEquipoClubId(partidoId, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + partidoId));
        return convocatoriaRepository.findByPartidoId(partidoId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public ConvocatoriaDTO create(ConvocatoriaRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(request.partidoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + request.partidoId()));
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));

        if (convocatoriaRepository.existsByPartidoIdAndJugadorId(request.partidoId(), request.jugadorId())) {
            throw new IllegalArgumentException("El jugador ya está convocado para este partido");
        }

        Convocatoria convocatoria = new Convocatoria();
        convocatoria.setPartido(partido);
        convocatoria.setJugador(jugador);
        convocatoria.setTipo(request.tipo());
        convocatoria.setMotivoBaja(request.motivoBaja());

        return toDTO(convocatoriaRepository.save(convocatoria));
    }

    @Transactional
    public ConvocatoriaDTO update(Long id, ConvocatoriaRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Convocatoria convocatoria = convocatoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Convocatoria no encontrada: " + id));
        if (!convocatoria.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Convocatoria no encontrada: " + id);
        }

        if (request.tipo() != null) convocatoria.setTipo(request.tipo());
        convocatoria.setMotivoBaja(request.motivoBaja());

        return toDTO(convocatoriaRepository.save(convocatoria));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Convocatoria convocatoria = convocatoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Convocatoria no encontrada: " + id));
        if (!convocatoria.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Convocatoria no encontrada: " + id);
        }
        convocatoriaRepository.delete(convocatoria);
    }

    private ConvocatoriaDTO toDTO(Convocatoria c) {
        return new ConvocatoriaDTO(
                c.getId(),
                c.getPartido().getId(),
                c.getJugador().getId(),
                c.getJugador().getNombre(),
                c.getJugador().getApellidos(),
                c.getJugador().getDorsal(),
                c.getJugador().getPosicion(),
                c.getTipo(),
                c.getMotivoBaja()
        );
    }
}