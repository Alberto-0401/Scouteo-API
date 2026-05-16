package com.scouteo.api.repository;

import com.scouteo.api.entity.AsistenciaEntrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AsistenciaEntrenamientoRepository extends JpaRepository<AsistenciaEntrenamiento, Long> {

    List<AsistenciaEntrenamiento> findByEntrenamientoId(Long entrenamientoId);

    Optional<AsistenciaEntrenamiento> findByEntrenamientoIdAndJugadorId(Long entrenamientoId, Long jugadorId);

    @Modifying
    @Query("DELETE FROM AsistenciaEntrenamiento a WHERE a.jugador.id = :jugadorId")
    void deleteByJugadorId(@Param("jugadorId") Long jugadorId);
}