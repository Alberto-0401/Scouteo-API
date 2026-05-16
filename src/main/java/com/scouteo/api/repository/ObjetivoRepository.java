package com.scouteo.api.repository;

import com.scouteo.api.entity.Objetivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ObjetivoRepository extends JpaRepository<Objetivo, Long> {

    List<Objetivo> findByEquipoClubId(Long clubId);

    List<Objetivo> findByJugadorEquipoClubId(Long clubId);

    @Modifying
    @Query("UPDATE Objetivo o SET o.jugador = null WHERE o.jugador.id = :jugadorId")
    void clearJugadorReference(@Param("jugadorId") Long jugadorId);
}