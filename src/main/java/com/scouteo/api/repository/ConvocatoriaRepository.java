package com.scouteo.api.repository;

import com.scouteo.api.entity.Convocatoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConvocatoriaRepository extends JpaRepository<Convocatoria, Long> {

    List<Convocatoria> findByPartidoId(Long partidoId);

    Optional<Convocatoria> findByPartidoIdAndJugadorId(Long partidoId, Long jugadorId);

    boolean existsByPartidoIdAndJugadorId(Long partidoId, Long jugadorId);

    @Modifying
    @Query("DELETE FROM Convocatoria c WHERE c.jugador.id = :jugadorId")
    void deleteByJugadorId(@Param("jugadorId") Long jugadorId);
}