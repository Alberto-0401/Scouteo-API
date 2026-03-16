package com.scouteo.api.repository;

import com.scouteo.api.entity.AsistenciaEntrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AsistenciaEntrenamientoRepository extends JpaRepository<AsistenciaEntrenamiento, Long> {

    List<AsistenciaEntrenamiento> findByEntrenamientoId(Long entrenamientoId);

    Optional<AsistenciaEntrenamiento> findByEntrenamientoIdAndJugadorId(Long entrenamientoId, Long jugadorId);
}