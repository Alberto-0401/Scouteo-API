package com.scouteo.api.service;

import com.scouteo.api.dto.PartidoCreateRequest;
import com.scouteo.api.dto.PartidoDTO;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Partido;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.EquipoEntrenadorRepository;
import com.scouteo.api.repository.EquipoRepository;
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
public class PartidoService {

    private final PartidoRepository partidoRepository;
    private final EquipoRepository equipoRepository;
    private final EquipoEntrenadorRepository equipoEntrenadorRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<PartidoDTO> findAll(Long equipoIdFilter, String temporada) {
        Usuario current = securityUtils.getCurrentUser();
        Long clubId = current.getClub().getId();

        if (equipoIdFilter != null) {
            if (temporada != null) {
                return partidoRepository.findByEquipoIdAndTemporadaOrderByFechaHoraDesc(equipoIdFilter, temporada)
                        .stream().map(this::toDTO).toList();
            }
            return partidoRepository.findByEquipoIdOrderByFechaHoraDesc(equipoIdFilter)
                    .stream().map(this::toDTO).toList();
        }

        if (current.getRol() == RolUsuario.directiva) {
            if (temporada != null) {
                return partidoRepository.findByClubIdAndTemporadaOrderByFechaHoraDesc(clubId, temporada)
                        .stream().map(this::toDTO).toList();
            }
            return partidoRepository.findByClubIdOrderByFechaHoraDesc(clubId)
                    .stream().map(this::toDTO).toList();
        } else if (current.getRol() == RolUsuario.jugador) {
            return jugadorRepository.findByUsuarioId(current.getId())
                    .map(j -> partidoRepository.findByEquipoIdOrderByFechaHoraDesc(j.getEquipo().getId())
                            .stream().map(this::toDTO).toList())
                    .orElse(List.of());
        } else {
            List<Long> equipoIds = equipoEntrenadorRepository.findEquipoIdsByUsuarioId(current.getId());
            if (equipoIds.isEmpty()) return List.of();
            return partidoRepository.findByEquipoIdIn(equipoIds)
                    .stream().map(this::toDTO).toList();
        }
    }

    @Transactional(readOnly = true)
    public PartidoDTO findById(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + id));
        return toDTO(partido);
    }

    @Transactional
    public PartidoDTO create(PartidoCreateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));

        Partido partido = new Partido();
        partido.setEquipo(equipo);
        partido.setFechaHora(request.fechaHora());
        partido.setRival(request.rival());
        partido.setTipo(request.tipo());
        partido.setCampo(request.campo());
        partido.setSuperficie(request.superficie());
        partido.setCompeticion(request.competicion());
        partido.setTemporada(request.temporada());
        partido.setFormacion(request.formacion());
        partido.setGolesFavor(request.golesFavor() != null ? request.golesFavor() : 0);
        partido.setGolesContra(request.golesContra() != null ? request.golesContra() : 0);
        partido.setPosesionPct(request.posesionPct());
        partido.setTirosTotales(request.tirosTotales());
        partido.setTirosAPuerta(request.tirosAPuerta());
        partido.setCorners(request.corners());
        partido.setFaltas(request.faltas());
        partido.setNotas(request.notas());

        return toDTO(partidoRepository.save(partido));
    }

    @Transactional
    public PartidoDTO update(Long id, PartidoCreateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + id));

        if (request.equipoId() != null) {
            Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));
            partido.setEquipo(equipo);
        }
        if (request.fechaHora() != null) partido.setFechaHora(request.fechaHora());
        if (request.rival() != null) partido.setRival(request.rival());
        if (request.tipo() != null) partido.setTipo(request.tipo());
        if (request.campo() != null) partido.setCampo(request.campo());
        if (request.superficie() != null) partido.setSuperficie(request.superficie());
        if (request.competicion() != null) partido.setCompeticion(request.competicion());
        if (request.temporada() != null) partido.setTemporada(request.temporada());
        if (request.formacion() != null) partido.setFormacion(request.formacion());
        if (request.golesFavor() != null) partido.setGolesFavor(request.golesFavor());
        if (request.golesContra() != null) partido.setGolesContra(request.golesContra());
        if (request.posesionPct() != null) partido.setPosesionPct(request.posesionPct());
        if (request.tirosTotales() != null) partido.setTirosTotales(request.tirosTotales());
        if (request.tirosAPuerta() != null) partido.setTirosAPuerta(request.tirosAPuerta());
        if (request.corners() != null) partido.setCorners(request.corners());
        if (request.faltas() != null) partido.setFaltas(request.faltas());
        if (request.notas() != null) partido.setNotas(request.notas());

        return toDTO(partidoRepository.save(partido));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Partido partido = partidoRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Partido no encontrado: " + id));
        partidoRepository.delete(partido);
    }

    private PartidoDTO toDTO(Partido p) {
        return new PartidoDTO(
                p.getId(),
                p.getEquipo().getId(),
                p.getEquipo().getNombre(),
                p.getFechaHora(),
                p.getRival(),
                p.getTipo(),
                p.getCampo(),
                p.getSuperficie(),
                p.getCompeticion(),
                p.getTemporada(),
                p.getFormacion(),
                p.getGolesFavor(),
                p.getGolesContra(),
                p.getResultado(),
                p.getPosesionPct(),
                p.getTirosTotales(),
                p.getTirosAPuerta(),
                p.getCorners(),
                p.getFaltas(),
                p.getNotas(),
                p.getCreatedAt()
        );
    }
}