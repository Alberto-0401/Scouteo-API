package com.scouteo.api.service;

import com.scouteo.api.dto.EntrenamientoDTO;
import com.scouteo.api.dto.EntrenamientoRequest;
import com.scouteo.api.entity.Entrenamiento;
import com.scouteo.api.entity.Equipo;
import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import com.scouteo.api.repository.EntrenamientoRepository;
import com.scouteo.api.repository.EquipoEntrenadorRepository;
import com.scouteo.api.repository.EquipoRepository;
import com.scouteo.api.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenamientoService {

    private final EntrenamientoRepository entrenamientoRepository;
    private final EquipoRepository equipoRepository;
    private final EquipoEntrenadorRepository equipoEntrenadorRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<EntrenamientoDTO> findAll(Long equipoIdFilter) {
        Usuario current = securityUtils.getCurrentUser();
        Long clubId = current.getClub().getId();

        if (equipoIdFilter != null) {
            return entrenamientoRepository.findByEquipoIdOrderByFechaHoraDesc(equipoIdFilter)
                    .stream().map(this::toDTO).toList();
        }

        if (current.getRol() == RolUsuario.directiva) {
            return entrenamientoRepository.findByClubId(clubId)
                    .stream().map(this::toDTO).toList();
        } else {
            List<Long> equipoIds = equipoEntrenadorRepository.findEquipoIdsByUsuarioId(current.getId());
            if (equipoIds.isEmpty()) return List.of();
            return entrenamientoRepository.findByEquipoIdIn(equipoIds)
                    .stream().map(this::toDTO).toList();
        }
    }

    @Transactional(readOnly = true)
    public EntrenamientoDTO findById(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Entrenamiento entrenamiento = entrenamientoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entrenamiento no encontrado: " + id));
        if (!entrenamiento.getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Entrenamiento no encontrado: " + id);
        }
        return toDTO(entrenamiento);
    }

    @Transactional
    public EntrenamientoDTO create(EntrenamientoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Equipo equipo = equipoRepository.findByIdAndClubId(request.equipoId(), clubId)
                .orElseThrow(() -> new EntityNotFoundException("Equipo no encontrado: " + request.equipoId()));

        Entrenamiento entrenamiento = new Entrenamiento();
        entrenamiento.setEquipo(equipo);
        entrenamiento.setFechaHora(request.fechaHora());
        entrenamiento.setDuracionMin(request.duracionMin());
        entrenamiento.setTipo(request.tipo());
        entrenamiento.setIntensidad(request.intensidad());
        entrenamiento.setObjetivos(request.objetivos());
        entrenamiento.setObservaciones(request.observaciones());

        return toDTO(entrenamientoRepository.save(entrenamiento));
    }

    @Transactional
    public EntrenamientoDTO update(Long id, EntrenamientoRequest request) {
        Long clubId = securityUtils.getCurrentClubId();
        Entrenamiento entrenamiento = entrenamientoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entrenamiento no encontrado: " + id));
        if (!entrenamiento.getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Entrenamiento no encontrado: " + id);
        }

        if (request.fechaHora() != null) entrenamiento.setFechaHora(request.fechaHora());
        if (request.duracionMin() != null) entrenamiento.setDuracionMin(request.duracionMin());
        if (request.tipo() != null) entrenamiento.setTipo(request.tipo());
        if (request.intensidad() != null) entrenamiento.setIntensidad(request.intensidad());
        if (request.objetivos() != null) entrenamiento.setObjetivos(request.objetivos());
        if (request.observaciones() != null) entrenamiento.setObservaciones(request.observaciones());

        return toDTO(entrenamientoRepository.save(entrenamiento));
    }

    @Transactional
    public void delete(Long id) {
        Long clubId = securityUtils.getCurrentClubId();
        Entrenamiento entrenamiento = entrenamientoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entrenamiento no encontrado: " + id));
        if (!entrenamiento.getEquipo().getClub().getId().equals(clubId)) {
            throw new EntityNotFoundException("Entrenamiento no encontrado: " + id);
        }
        entrenamientoRepository.delete(entrenamiento);
    }

    private EntrenamientoDTO toDTO(Entrenamiento e) {
        return new EntrenamientoDTO(
                e.getId(),
                e.getEquipo().getId(),
                e.getEquipo().getNombre(),
                e.getFechaHora(),
                e.getDuracionMin(),
                e.getTipo(),
                e.getIntensidad(),
                e.getObjetivos(),
                e.getObservaciones(),
                e.getCreatedAt()
        );
    }
}