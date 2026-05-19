package com.scouteo.api.service;

import com.scouteo.api.dto.JugadorCreateRequest;
import com.scouteo.api.dto.JugadorDTO;
import com.scouteo.api.dto.JugadorUpdateRequest;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.EstadoJugador;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.AlineacionRepository;
import com.scouteo.api.repository.AsistenciaEntrenamientoRepository;
import com.scouteo.api.repository.ConvocatoriaRepository;
import com.scouteo.api.repository.EquipoEntrenadorRepository;
import com.scouteo.api.repository.EquipoRepository;
import com.scouteo.api.repository.EventoPartidoRepository;
import com.scouteo.api.repository.HistorialMedicoRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.ObjetivoRepository;
import com.scouteo.api.repository.UsuarioRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final EquipoRepository equipoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EquipoEntrenadorRepository equipoEntrenadorRepository;
    private final AsistenciaEntrenamientoRepository asistenciaEntrenamientoRepository;
    private final AlineacionRepository alineacionRepository;
    private final ConvocatoriaRepository convocatoriaRepository;
    private final HistorialMedicoRepository historialMedicoRepository;
    private final ObjetivoRepository objetivoRepository;
    private final EventoPartidoRepository eventoPartidoRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<JugadorDTO> findAll(Long equipoId) {
        Usuario current = securityUtils.getCurrentUser();
        if (equipoId != null) {
            return jugadorRepository.findByEquipoId(equipoId)
                    .stream().map(this::toDTO).toList();
        }
        if (current.getRol() == RolUsuario.directiva) {
            return jugadorRepository.findActivosByClubId(current.getClub().getId())
                    .stream().map(this::toDTO).toList();
        } else {
            List<Long> equipoIds = equipoEntrenadorRepository.findEquipoIdsByUsuarioId(current.getId());
            if (equipoIds.isEmpty()) return List.of();
            return jugadorRepository.findByEquipoIdIn(equipoIds)
                    .stream().map(this::toDTO).toList();
        }
    }

    @Transactional(readOnly = true)
    public JugadorDTO findById(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + id));
        return toDTO(jugador);
    }

    @Transactional
    public JugadorDTO create(JugadorCreateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));

        Jugador jugador = new Jugador();
        jugador.setEquipo(equipo);
        jugador.setNombre(request.nombre());
        jugador.setApellidos(request.apellidos());
        jugador.setFechaNacimiento(request.fechaNacimiento());
        jugador.setDorsal(request.dorsal());
        jugador.setPosicion(request.posicion());
        jugador.setPiernaDominante(request.piernaDominante());
        jugador.setAlturaCm(request.alturaCm());
        jugador.setPesoKg(request.pesoKg());
        jugador.setFotoUrl(request.fotoUrl());
        jugador.setContactoEmergencia(request.contactoEmergencia());
        jugador.setTelefonoEmergencia(request.telefonoEmergencia());
        jugador.setFechaAlta(request.fechaAlta());
        jugador.setEstado(request.estado() != null ? request.estado() : EstadoJugador.activo);
        jugador.setObservaciones(request.observaciones());

        if (request.usuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(request.usuarioId())
                    .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + request.usuarioId()));
            jugador.setUsuario(usuario);
        }

        return toDTO(jugadorRepository.save(jugador));
    }

    @Transactional
    public JugadorDTO update(Long id, JugadorUpdateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + id));

        if (request.equipoId() != null) {
            Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                    .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));
            jugador.setEquipo(equipo);
        }
        if (request.usuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(request.usuarioId())
                    .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + request.usuarioId()));
            jugador.setUsuario(usuario);
        }
        if (request.nombre() != null) jugador.setNombre(request.nombre());
        if (request.apellidos() != null) jugador.setApellidos(request.apellidos());
        if (request.fechaNacimiento() != null) jugador.setFechaNacimiento(request.fechaNacimiento());
        if (request.dorsal() != null) jugador.setDorsal(request.dorsal());
        if (request.posicion() != null) jugador.setPosicion(request.posicion());
        if (request.piernaDominante() != null) jugador.setPiernaDominante(request.piernaDominante());
        if (request.alturaCm() != null) jugador.setAlturaCm(request.alturaCm());
        if (request.pesoKg() != null) jugador.setPesoKg(request.pesoKg());
        if (request.fotoUrl() != null) jugador.setFotoUrl(request.fotoUrl());
        if (request.contactoEmergencia() != null) jugador.setContactoEmergencia(request.contactoEmergencia());
        if (request.telefonoEmergencia() != null) jugador.setTelefonoEmergencia(request.telefonoEmergencia());
        if (request.fechaAlta() != null) jugador.setFechaAlta(request.fechaAlta());
        if (request.estado() != null) jugador.setEstado(request.estado());
        if (request.observaciones() != null) jugador.setObservaciones(request.observaciones());

        return toDTO(jugadorRepository.save(jugador));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Jugador jugador = jugadorRepository.findByIdAndEquipoClubId(id, clubId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado: " + id));

        asistenciaEntrenamientoRepository.deleteByJugadorId(id);
        alineacionRepository.deleteByJugadorId(id);
        convocatoriaRepository.deleteByJugadorId(id);
        historialMedicoRepository.deleteByJugadorId(id);
        eventoPartidoRepository.clearJugadorReference(id);
        eventoPartidoRepository.clearJugador2Reference(id);
        objetivoRepository.clearJugadorReference(id);

        jugadorRepository.delete(jugador);
    }

    private JugadorDTO toDTO(Jugador j) {
        return new JugadorDTO(
                j.getId(),
                j.getEquipo().getId(),
                j.getEquipo().getNombre(),
                j.getEquipo().getClub().getId(),
                j.getUsuario() != null ? j.getUsuario().getId() : null,
                j.getNombre(),
                j.getApellidos(),
                j.getFechaNacimiento(),
                j.getDorsal(),
                j.getPosicion(),
                j.getPiernaDominante(),
                j.getAlturaCm(),
                j.getPesoKg(),
                j.getFotoUrl(),
                j.getContactoEmergencia(),
                j.getTelefonoEmergencia(),
                j.getFechaAlta(),
                j.getEstado(),
                j.getObservaciones(),
                j.getCreatedAt()
        );
    }
}