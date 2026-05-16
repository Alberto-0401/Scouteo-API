package com.scouteo.api.repository;

import com.scouteo.api.entity.EventoPartido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoPartidoRepository extends JpaRepository<EventoPartido, Long> {

    List<EventoPartido> findByPartidoIdOrderByMinutoAsc(Long partidoId);

    @Modifying
    @Query("UPDATE EventoPartido e SET e.jugador = null WHERE e.jugador.id = :jugadorId")
    void clearJugadorReference(@Param("jugadorId") Long jugadorId);

    @Modifying
    @Query("UPDATE EventoPartido e SET e.jugador2 = null WHERE e.jugador2.id = :jugadorId")
    void clearJugador2Reference(@Param("jugadorId") Long jugadorId);
}