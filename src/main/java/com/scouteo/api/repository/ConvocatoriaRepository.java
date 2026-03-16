package com.scouteo.api.repository;

import com.scouteo.api.entity.Convocatoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConvocatoriaRepository extends JpaRepository<Convocatoria, Long> {

    List<Convocatoria> findByPartidoId(Long partidoId);

    Optional<Convocatoria> findByPartidoIdAndJugadorId(Long partidoId, Long jugadorId);

    boolean existsByPartidoIdAndJugadorId(Long partidoId, Long jugadorId);
}