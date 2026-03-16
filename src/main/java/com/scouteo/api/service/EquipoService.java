package com.scouteo.api.service;

import com.scouteo.api.dto.EquipoDTO;
import com.scouteo.api.dto.EquipoRequest;
import com.scouteo.api.entity.Club;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.repository.ClubRepository;
import com.scouteo.api.repository.EquipoRepository;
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
        equipo.setActivo(false);
        equipoRepository.save(equipo);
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