package com.scouteo.api.security;

import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityUtils {

    private final UsuarioRepository usuarioRepository;

    public Usuario getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new RuntimeException("No authenticated user");
        }
        String email = ((UserDetails) auth.getPrincipal()).getUsername();
        return usuarioRepository.findByEmailAndActivoTrue(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Long getCurrentClubId() {
        return getCurrentUser().getClub().getId();
    }

    public Long getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public RolUsuario getCurrentRol() {
        return getCurrentUser().getRol();
    }

    public boolean isDirectiva() {
        return getCurrentRol() == RolUsuario.directiva;
    }

    public boolean isEntrenador() {
        return getCurrentRol() == RolUsuario.entrenador;
    }
}