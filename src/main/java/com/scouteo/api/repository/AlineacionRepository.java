package com.scouteo.api.repository;

import com.scouteo.api.entity.Alineacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlineacionRepository extends JpaRepository<Alineacion, Long> {

    List<Alineacion> findByPartidoId(Long partidoId);

    @Query("SELECT a FROM Alineacion a WHERE a.jugador.id = :jugadorId ORDER BY a.partido.fechaHora DESC")
    List<Alineacion> findByJugadorId(@Param("jugadorId") Long jugadorId);

    boolean existsByPartidoIdAndJugadorId(Long partidoId, Long jugadorId);

    @Modifying
    @Query("DELETE FROM Alineacion a WHERE a.jugador.id = :jugadorId")
    void deleteByJugadorId(@Param("jugadorId") Long jugadorId);
}