package com.scouteo.api.repository;

import com.scouteo.api.entity.Objetivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ObjetivoRepository extends JpaRepository<Objetivo, Long> {

    List<Objetivo> findByClubIdOrderByFechaFinAsc(Long clubId);

    List<Objetivo> findByClubIdAndEquipoIdOrderByFechaFinAsc(Long clubId, Long equipoId);

    List<Objetivo> findByClubIdAndJugadorIdOrderByFechaFinAsc(Long clubId, Long jugadorId);
}