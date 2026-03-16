package com.scouteo.api.service;

import com.scouteo.api.dto.ClubDTO;
import com.scouteo.api.dto.ClubUpdateRequest;
import com.scouteo.api.entity.Club;
import com.scouteo.api.repository.ClubRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;

    @Transactional(readOnly = true)
    public List<ClubDTO> findAll() {
        return clubRepository.findByActivoTrue().stream().map(this::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ClubDTO findById(Long id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + id));
        return toDTO(club);
    }

    @Transactional
    public ClubDTO update(Long id, ClubUpdateRequest request) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Club no encontrado: " + id));

        if (request.nombre() != null) club.setNombre(request.nombre());
        if (request.ciudad() != null) club.setCiudad(request.ciudad());
        if (request.escudoUrl() != null) club.setEscudoUrl(request.escudoUrl());
        if (request.colorPrincipal() != null) club.setColorPrincipal(request.colorPrincipal());
        if (request.colorSecundario() != null) club.setColorSecundario(request.colorSecundario());
        if (request.activo() != null) club.setActivo(request.activo());

        return toDTO(clubRepository.save(club));
    }

    private ClubDTO toDTO(Club c) {
        return new ClubDTO(
                c.getId(),
                c.getNombre(),
                c.getCiudad(),
                c.getEscudoUrl(),
                c.getColorPrincipal(),
                c.getColorSecundario(),
                c.getActivo(),
                c.getCreatedAt()
        );
    }
}