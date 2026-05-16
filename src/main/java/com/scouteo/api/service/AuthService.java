package com.scouteo.api.service;

import com.scouteo.api.dto.LoginRequest;
import com.scouteo.api.dto.LoginResponse;
import com.scouteo.api.dto.RegisterRequest;
import com.scouteo.api.dto.UsuarioDTO;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.EquipoEntrenadorRepository;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.repository.UsuarioRepository;
import com.scouteo.api.security.JwtUtil;
import com.scouteo.api.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final ClubRepository clubRepository;
    private final EquipoEntrenadorRepository equipoEntrenadorRepository;
    private final JugadorRepository jugadorRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final SecurityUtils securityUtils;

    @Transactional
    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        Usuario usuario = usuarioRepository.findByEmailAndActivoTrue(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        usuario.setUltimoAcceso(LocalDateTime.now());
        usuarioRepository.save(usuario);

        Long equipoId = null;
        if (usuario.getRol() == RolUsuario.entrenador) {
            List<Long> equipoIds = equipoEntrenadorRepository.findEquipoIdsByUsuarioId(usuario.getId());
            if (!equipoIds.isEmpty()) {
                equipoId = equipoIds.get(0);
            }
        }

        Long jugadorId = null;
        if (usuario.getRol() == RolUsuario.jugador) {
            jugadorId = jugadorRepository.findByUsuarioId(usuario.getId())
                    .map(j -> j.getId())
                    .orElse(null);
        }

        String token = jwtUtil.generateToken(
                usuario.getEmail(),
                usuario.getClub().getId(),
                usuario.getId(),
                usuario.getRol().name()
        );

        return new LoginResponse(
                token,
                usuario.getRol().name(),
                usuario.getNombre(),
                usuario.getApellidos(),
                usuario.getClub().getId(),
                equipoId,
                usuario.getId(),
                jugadorId
        );
    }

    @Transactional(readOnly = true)
    public UsuarioDTO me() {
        Usuario usuario = securityUtils.getCurrentUser();
        return toDTO(usuario);
    }

    @Transactional
    public LoginResponse register(RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("El email ya está en uso: " + request.email());
        }

        Club club = new Club();
        club.setNombre(request.clubNombre());
        club.setActivo(true);
        club = clubRepository.save(club);

        Usuario usuario = new Usuario();
        usuario.setClub(club);
        usuario.setEmail(request.email().trim().toLowerCase());
        usuario.setPasswordHash(passwordEncoder.encode(request.password()));
        usuario.setRol(RolUsuario.directiva);
        usuario.setNombre(request.nombre());
        usuario.setApellidos(request.apellidos());
        usuario.setActivo(true);
        usuario = usuarioRepository.save(usuario);

        String token = jwtUtil.generateToken(
                usuario.getEmail(),
                club.getId(),
                usuario.getId(),
                usuario.getRol().name()
        );

        return new LoginResponse(
                token,
                usuario.getRol().name(),
                usuario.getNombre(),
                usuario.getApellidos(),
                club.getId(),
                null,
                usuario.getId(),
                null
        );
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