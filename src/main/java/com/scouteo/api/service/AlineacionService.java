package com.scouteo.api.service;

import com.scouteo.api.dto.AlineacionCreateRequest;
import com.scouteo.api.dto.AlineacionDTO;
import com.scouteo.api.entity.Alineacion;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Partido;
import com.scouteo.api.repository.AlineacionRepository;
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
public class AlineacionService {

    private final AlineacionRepository alineacionRepository;
    private final PartidoRepository partidoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<AlineacionDTO> findByPartido(Long partidoId) {
        Long clubId = securityUtils.getCurrentClubId();
        partidoRepository.findByIdAndEquipoClubId(partidoId, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + partidoId));
        return alineacionRepository.findByPartidoId(partidoId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public AlineacionDTO create(AlineacionCreateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(request.partidoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + request.partidoId()));
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(request.jugadorId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + request.jugadorId()));

        Alineacion alineacion = new Alineacion();
        alineacion.setPartido(partido);
        alineacion.setJugador(jugador);
        alineacion.setMinutoEntrada(request.minutoEntrada() != null ? request.minutoEntrada() : 0);
        alineacion.setMinutoSalida(request.minutoSalida() != null ? request.minutoSalida() : 90);
        alineacion.setPosicionPartido(request.posicionPartido());
        alineacion.setGoles(request.goles() != null ? request.goles() : 0);
        alineacion.setAsistencias(request.asistencias() != null ? request.asistencias() : 0);
        alineacion.setTarjetasAmarillas(request.tarjetasAmarillas() != null ? request.tarjetasAmarillas() : 0);
        alineacion.setTarjetasRojas(request.tarjetasRojas() != null ? request.tarjetasRojas() : 0);
        alineacion.setParadas(request.paradas() != null ? request.paradas() : 0);
        alineacion.setGolesEncajados(request.golesEncajados() != null ? request.golesEncajados() : 0);
        alineacion.setPorteriaCero(request.porteriaCero() != null ? request.porteriaCero() : false);
        alineacion.setValoracion(request.valoracion());
        alineacion.setNotaEntrenador(request.notaEntrenador());

        return toDTO(alineacionRepository.save(alineacion));
    }

    @Transactional
    public AlineacionDTO update(Long id, AlineacionCreateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Alineacion alineacion = alineacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alineacion no encontrada: " + id));

        if (!alineacion.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Alineacion no encontrada: " + id);
        }

        if (request.minutoEntrada() != null) alineacion.setMinutoEntrada(request.minutoEntrada());
        if (request.minutoSalida() != null) alineacion.setMinutoSalida(request.minutoSalida());
        if (request.posicionPartido() != null) alineacion.setPosicionPartido(request.posicionPartido());
        if (request.goles() != null) alineacion.setGoles(request.goles());
        if (request.asistencias() != null) alineacion.setAsistencias(request.asistencias());
        if (request.tarjetasAmarillas() != null) alineacion.setTarjetasAmarillas(request.tarjetasAmarillas());
        if (request.tarjetasRojas() != null) alineacion.setTarjetasRojas(request.tarjetasRojas());
        if (request.paradas() != null) alineacion.setParadas(request.paradas());
        if (request.golesEncajados() != null) alineacion.setGolesEncajados(request.golesEncajados());
        if (request.porteriaCero() != null) alineacion.setPorteriaCero(request.porteriaCero());
        if (request.valoracion() != null) alineacion.setValoracion(request.valoracion());
        if (request.notaEntrenador() != null) alineacion.setNotaEntrenador(request.notaEntrenador());

        return toDTO(alineacionRepository.save(alineacion));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Alineacion alineacion = alineacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alineacion no encontrada: " + id));
        if (!alineacion.getPartido().getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Alineacion no encontrada: " + id);
        }
        alineacionRepository.delete(alineacion);
    }

    private AlineacionDTO toDTO(Alineacion a) {
        return new AlineacionDTO(
                a.getId(),
                a.getPartido().getId(),
                a.getJugador().getId(),
                a.getJugador().getNombre(),
                a.getJugador().getApellidos(),
                a.getJugador().getDorsal(),
                a.getMinutoEntrada(),
                a.getMinutoSalida(),
                a.getMinutosJugados(),
                a.getPosicionPartido(),
                a.getGoles(),
                a.getAsistencias(),
                a.getTarjetasAmarillas(),
                a.getTarjetasRojas(),
                a.getParadas(),
                a.getGolesEncajados(),
                a.getPorteriaCero(),
                a.getValoracion(),
                a.getNotaEntrenador()
        );
    }
}