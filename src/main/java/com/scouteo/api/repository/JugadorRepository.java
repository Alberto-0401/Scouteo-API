package com.scouteo.api.repository;

import com.scouteo.api.dto.JugadorEstadisticasDTO;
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

    Optional<Jugador> findByUsuarioId(Long usuarioId);

    @Query("SELECT j FROM Jugador j WHERE j.equipo.id IN :equipoIds")
    List<Jugador> findByEquipoIdIn(@Param("equipoIds") List<Long> equipoIds);

    @Query("""
        SELECT new com.scouteo.api.dto.JugadorEstadisticasDTO(
            j.id, j.nombre, j.apellidos, CAST(j.posicion AS string), CAST(j.dorsal AS integer),
            COUNT(a.id), COALESCE(SUM(CAST(a.minutoSalida AS long) - CAST(a.minutoEntrada AS long)), 0L),
            COALESCE(SUM(CAST(a.goles AS long)), 0L),
            COALESCE(SUM(CAST(a.asistencias AS long)), 0L),
            COALESCE(SUM(CAST(a.tarjetasAmarillas AS long)), 0L),
            COALESCE(SUM(CAST(a.tarjetasRojas AS long)), 0L),
            COALESCE(SUM(CAST(a.paradas AS long)), 0L),
            COALESCE(SUM(CAST(a.golesEncajados AS long)), 0L),
            COALESCE(SUM(CASE WHEN a.porteriaCero = true THEN 1L ELSE 0L END), 0L),
            AVG(a.valoracion)
        )
        FROM Jugador j LEFT JOIN Alineacion a ON a.jugador = j
        WHERE j.id = :jugadorId
        GROUP BY j.id, j.nombre, j.apellidos, j.posicion, j.dorsal
    """)
    Optional<JugadorEstadisticasDTO> findEstadisticasByJugadorId(@Param("jugadorId") Long jugadorId);
}