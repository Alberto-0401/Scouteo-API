package com.scouteo.api.service;

import com.scouteo.api.dto.ConfiguracionDTO;
import com.scouteo.api.dto.ConfiguracionUpdateRequest;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Configuracion;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.ConfiguracionRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ConfiguracionService {

    private final ConfiguracionRepository configuracionRepository;
    private final ClubRepository clubRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public ConfiguracionDTO findByClub() {
        Long clubId = securityUtils.getCurrentClubId();
        Configuracion config = configuracionRepository.findByClubId(clubId)
                .orElseThrow(() -> new EntityNotFoundException("Configuracion no encontrada para club: " + clubId));
        return toDTO(config);
    }

    @Transactional
    public ConfiguracionDTO update(ConfiguracionUpdateRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Configuracion config = configuracionRepository.findByClubId(clubId)
                .orElseGet(() -> {
                    Club club = clubRepository.findById(clubId)
                            .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + clubId));
                    Configuracion newConfig = new Configuracion();
                    newConfig.setClub(club);
                    return newConfig;
                });

        if (request.nombreClub() != null) config.setNombreClub(request.nombreClub());
        if (request.localidad() != null) config.setLocalidad(request.localidad());
        if (request.presidente() != null) config.setPresidente(request.presidente());
        if (request.email() != null) config.setEmail(request.email());
        if (request.telefono() != null) config.setTelefono(request.telefono());
        if (request.temporadaActual() != null) config.setTemporadaActual(request.temporadaActual());
        if (request.escudo() != null) {
            try {
                config.setEscudo(java.util.Base64.getDecoder().decode(request.escudo()));
            } catch (IllegalArgumentException ignored) {}
        }

        return toDTO(configuracionRepository.save(config));
    }

    private ConfiguracionDTO toDTO(Configuracion c) {
        return new ConfiguracionDTO(
                c.getIdConfig(),
                c.getClub().getId(),
                c.getNombreClub(),
                c.getLocalidad(),
                c.getPresidente(),
                c.getEmail(),
                c.getTelefono(),
                c.getTemporadaActual(),
                c.getEscudo()
        );
    }
}