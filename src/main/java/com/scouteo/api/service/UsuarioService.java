package com.scouteo.api.service;

import com.scouteo.api.dto.UsuarioCreateRequest;
import com.scouteo.api.dto.UsuarioDTO;
import com.scouteo.api.dto.UsuarioUpdateRequest;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.ConfiguracionRepository;
import com.scouteo.api.repository.EntrenamientoRepository;
import com.scouteo.api.repository.EquipoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.PartidoRepository;
import com.scouteo.api.repository.UsuarioRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ClubRepository clubRepository;
    private final EquipoRepository equipoRepository;
    private final PartidoRepository partidoRepository;
    private final EntrenamientoRepository entrenamientoRepository;
    private final JugadorRepository jugadorRepository;
    private final ConfiguracionRepository configuracionRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<UsuarioDTO> findAll(String rol) {
        Long clubId = securityUtils.getCurrentClubId();
        if (rol != null && !rol.isBlank()) {
            try {
                RolUsuario rolEnum = RolUsuario.valueOf(rol.toLowerCase());
                return usuarioRepository.findByClubIdAndRolAndActivoTrue(clubId, rolEnum)
                        .stream().map(this::toDTO).toList();
            } catch (IllegalArgumentException ignored) {
            }
        }
        return usuarioRepository.findByClubIdAndActivoTrue(clubId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioDTO findById(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));
        if (!usuario.getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Usuario no encontrado: " + id);
        }
        return toDTO(usuario);
    }

    @Transactional
    public UsuarioDTO create(UsuarioCreateRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("El email ya está en uso: " + request.email());
        }

        Long clubId = securityUtils.getCurrentClubId();
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + clubId));

        Usuario current = securityUtils.getCurrentUser();

        Usuario usuario = new Usuario();
        usuario.setClub(club);
        usuario.setCreadoPor(current);
        usuario.setEmail(request.email());
        usuario.setPasswordHash(passwordEncoder.encode(request.password()));
        usuario.setRol(request.rol());
        usuario.setNombre(request.nombre());
        usuario.setApellidos(request.apellidos());
        usuario.setTelefono(request.telefono());
        usuario.setFotoUrl(request.fotoUrl());
        usuario.setActivo(true);

        return toDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioDTO update(Long id, UsuarioUpdateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));
        if (!usuario.getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Usuario no encontrado: " + id);
        }

        if (request.nombre() != null) usuario.setNombre(request.nombre());
        if (request.apellidos() != null) usuario.setApellidos(request.apellidos());
        if (request.telefono() != null) usuario.setTelefono(request.telefono());
        if (request.fotoUrl() != null) usuario.setFotoUrl(request.fotoUrl());
        if (request.password() != null && !request.password().isBlank()) {
            usuario.setPasswordHash(passwordEncoder.encode(request.password()));
        }

        return toDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public boolean delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));
        if (!usuario.getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Usuario no encontrado: " + id);
        }

        usuarioRepository.deleteById(id);

        if (usuario.getRol() == RolUsuario.directiva) {
            boolean quedanDirectivos = !usuarioRepository
                    .findByClubIdAndRolAndActivoTrue(clubId, RolUsuario.directiva).isEmpty();
            if (!quedanDirectivos) {
                eliminarClub(clubId);
                return true;
            }
        }
        return false;
    }

    private void eliminarClub(Long clubId) {
        List<Long> equipoIds = equipoRepository.findByClubId(clubId)
                .stream().map(Equipo::getId).toList();

        if (!equipoIds.isEmpty()) {
            // partidos → cascada BD: alineaciones, convocatorias, eventos_partido
            partidoRepository.deleteAllByEquipoIdIn(equipoIds);
            // entrenamientos → cascada BD: asistencia_entrenamiento
            entrenamientoRepository.deleteAllByEquipoIdIn(equipoIds);
            // jugadores → cascada BD: historial_medico, objetivos
            jugadorRepository.deleteAllByEquipoIdIn(equipoIds);
            // equipos → cascada BD: equipo_entrenador
            equipoRepository.deleteAllById(equipoIds);
        }

        configuracionRepository.deleteByClubId(clubId);
        // usuarios restantes (entrenadores, etc.) → cascada BD: permisos_usuario
        usuarioRepository.deleteAllByClubId(clubId);
        clubRepository.deleteById(clubId);
    }

    private UsuarioDTO toDTO(Usuario u) {
        return new UsuarioDTO(
                u.getId(),
                u.getClub().getId(),
                u.getEmail(),
                u.getRol(),
                u.getNombre(),
                u.getApellidos(),
                u.getTelefono(),
                u.getFotoUrl(),
                u.getActivo(),
                u.getCreatedAt()
        );
    }
}