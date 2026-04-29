package com.scouteo.api.repository;

import com.scouteo.api.entity.HistorialMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialMedicoRepository extends JpaRepository<HistorialMedico, Long> {

    List<HistorialMedico> findByJugadorIdOrderByFechaLesionDesc(Long jugadorId);
}