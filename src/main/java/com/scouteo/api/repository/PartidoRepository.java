package com.scouteo.api.repository;

import com.scouteo.api.entity.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {

    List<Partido> findByEquipoIdOrderByFechaHoraDesc(Long equipoId);

    List<Partido> findByEquipoIdAndTemporadaOrderByFechaHoraDesc(Long equipoId, String temporada);

    @Query("SELECT p FROM Partido p WHERE p.equipo.club.id = :clubId ORDER BY p.fechaHora DESC")
    List<Partido> findByClubIdOrderByFechaHoraDesc(@Param("clubId") Long clubId);

    @Query("SELECT p FROM Partido p WHERE p.equipo.club.id = :clubId AND p.temporada = :temporada ORDER BY p.fechaHora DESC")
    List<Partido> findByClubIdAndTemporadaOrderByFechaHoraDesc(@Param("clubId") Long clubId, @Param("temporada") String temporada);

    @Query("SELECT p FROM Partido p WHERE p.equipo.id IN :equipoIds ORDER BY p.fechaHora DESC")
    List<Partido> findByEquipoIdIn(@Param("equipoIds") List<Long> equipoIds);

    Optional<Partido> findByIdAndEquipoClubId(Long id, Long clubId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM Partido p WHERE p.equipo.id IN :equipoIds")
    void deleteAllByEquipoIdIn(@Param("equipoIds") List<Long> equipoIds);
}