package com.scouteo.api.service;

import com.scouteo.api.dto.EquipoDTO;
import com.scouteo.api.dto.EquipoRequest;
import com.scouteo.api.dto.UsuarioDTO;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.EquipoEntrenador;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.EntrenamientoRepository;
import com.scouteo.api.repository.EquipoEntrenadorRepository;
import com.scouteo.api.repository.EquipoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.PartidoRepository;
import com.scouteo.api.repository.UsuarioRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final ClubRepository clubRepository;
    private final EquipoEntrenadorRepository equipoEntrenadorRepository;
    private final UsuarioRepository usuarioRepository;
    private final PartidoRepository partidoRepository;
    private final EntrenamientoRepository entrenamientoRepository;
    private final JugadorRepository jugadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<EquipoDTO> findAll() {
        Long clubId = securityUtils.getCurrentClubId();
        return equipoRepository.findByClubIdAndActivoTrue(clubId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public EquipoDTO findById(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + id));
        return toDTO(equipo);
    }

    @Transactional
    public EquipoDTO create(EquipoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + clubId));

        Equipo equipo = new Equipo();
        equipo.setClub(club);
        equipo.setNombre(request.nombre());
        equipo.setCategoria(request.categoria());
        equipo.setTemporada(request.temporada());
        equipo.setCampo(request.campo());
        equipo.setEscudoUrl(request.escudoUrl());
        equipo.setActivo(true);

        return toDTO(equipoRepository.save(equipo));
    }

    @Transactional
    public EquipoDTO update(Long id, EquipoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + id));

        if (request.nombre() != null) equipo.setNombre(request.nombre());
        if (request.categoria() != null) equipo.setCategoria(request.categoria());
        if (request.temporada() != null) equipo.setTemporada(request.temporada());
        if (request.campo() != null) equipo.setCampo(request.campo());
        if (request.escudoUrl() != null) equipo.setEscudoUrl(request.escudoUrl());

        return toDTO(equipoRepository.save(equipo));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + id));

        List<Long> equipoIds = List.of(equipo.getId());
        partidoRepository.deleteAllByEquipoIdIn(equipoIds);
        entrenamientoRepository.deleteAllByEquipoIdIn(equipoIds);
        jugadorRepository.deleteAllByEquipoIdIn(equipoIds);
        equipoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> getEntrenadores(Long equipoId) {
        return equipoEntrenadorRepository.findByEquipoIdAndActivoTrue(equipoId)
                .stream()
                .map(ee -> toUsuarioDTO(ee.getUsuario()))
                .toList();
    }

    @Transactional
    public void asignarEntrenador(Long equipoId, Long usuarioId) {
        if (equipoEntrenadorRepository.findByEquipoIdAndUsuarioIdAndActivoTrue(equipoId, usuarioId).isPresent()) {
            return;
        }
        Equipo equipo = equipoRepository.findById(equipoId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + equipoId));
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + usuarioId));
        EquipoEntrenador ee = new EquipoEntrenador();
        ee.setEquipo(equipo);
        ee.setUsuario(usuario);
        ee.setRolStaff("entrenador");
        ee.setActivo(true);
        equipoEntrenadorRepository.save(ee);
    }

    @Transactional
    public void quitarEntrenador(Long equipoId, Long usuarioId) {
        equipoEntrenadorRepository.deleteByEquipoIdAndUsuarioId(equipoId, usuarioId);
    }

    private UsuarioDTO toUsuarioDTO(Usuario u) {
        return new UsuarioDTO(u.getId(), u.getClub().getId(), u.getEmail(), u.getRol(),
                u.getNombre(), u.getApellidos(), u.getTelefono(), u.getFotoUrl(),
                u.getActivo(), u.getCreatedAt());
    }

    private EquipoDTO toDTO(Equipo e) {
        return new EquipoDTO(
                e.getId(),
                e.getClub().getId(),
                e.getNombre(),
                e.getCategoria(),
                e.getTemporada(),
                e.getCampo(),
                e.getEscudoUrl(),
                e.getActivo(),
                e.getCreatedAt()
        );
    }
}