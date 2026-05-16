package com.scouteo.api.repository;

import com.scouteo.api.entity.HistorialMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialMedicoRepository extends JpaRepository<HistorialMedico, Long> {

    List<HistorialMedico> findByJugadorIdOrderByFechaLesionDesc(Long jugadorId);

    @Modifying
    @Query("DELETE FROM HistorialMedico h WHERE h.jugador.id = :jugadorId")
    void deleteByJugadorId(@Param("jugadorId") Long jugadorId);
}