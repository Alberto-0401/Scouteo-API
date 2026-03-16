package com.scouteo.api.repository;

import com.scouteo.api.entity.Jugador;
import com.scouteo.api.entity.enums.EstadoJugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByEquipoId(Long equipoId);

    List<Jugador> findByEquipoIdAndEstadoNot(Long equipoId, EstadoJugador estado);

    @Query("SELECT j FROM Jugador j WHERE j.equipo.club.id = :clubId AND j.estado <> 'baja'")
    List<Jugador> findActivosByClubId(@Param("clubId") Long clubId);

    @Query("SELECT j FROM Jugador j WHERE j.equipo.club.id = :clubId")
    List<Jugador> findAllByClubId(@Param("clubId") Long clubId);

    Optional<Jugador> findByIdAndEquipoClubId(Long id, Long clubId);

    @Query("SELECT j FROM Jugador j WHERE j.equipo.id IN :equipoIds")
    List<Jugador> findByEquipoIdIn(@Param("equipoIds") List<Long> equipoIds);
}