package com.scouteo.api.repository;

import com.scouteo.api.entity.EventoPartido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoPartidoRepository extends JpaRepository<EventoPartido, Long> {

    List<EventoPartido> findByPartidoIdOrderByMinutoAsc(Long partidoId);
}