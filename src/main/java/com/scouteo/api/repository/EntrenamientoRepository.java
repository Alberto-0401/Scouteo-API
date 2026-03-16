package com.scouteo.api.repository;

import com.scouteo.api.entity.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntrenamientoRepository extends JpaRepository<Entrenamiento, Long> {

    List<Entrenamiento> findByEquipoIdOrderByFechaHoraDesc(Long equipoId);

    @Query("SELECT e FROM Entrenamiento e WHERE e.equipo.id IN :equipoIds ORDER BY e.fechaHora DESC")
    List<Entrenamiento> findByEquipoIdIn(@Param("equipoIds") List<Long> equipoIds);

    @Query("SELECT e FROM Entrenamiento e WHERE e.equipo.club.id = :clubId ORDER BY e.fechaHora DESC")
    List<Entrenamiento> findByClubId(@Param("clubId") Long clubId);
}