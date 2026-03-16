package com.scouteo.api.repository;

import com.scouteo.api.dto.RankingEntryDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RankingRepository {

    private final EntityManager em;

    public List<RankingEntryDTO> topGoleadores(Long clubId, Long equipoId, String temporada) {
        StringBuilder jpql = new StringBuilder("""
                SELECT j.id, j.nombre, j.apellidos, j.dorsal, CAST(j.posicion AS string), e.nombre, SUM(a.goles)
                FROM Alineacion a
                JOIN a.jugador j
                JOIN j.equipo e
                WHERE e.club.id = :clubId
                """);
        if (equipoId != null) jpql.append(" AND e.id = :equipoId");
        if (temporada != null) jpql.append(" AND a.partido.temporada = :temporada");
        jpql.append(" GROUP BY j.id, j.nombre, j.apellidos, j.dorsal, j.posicion, e.nombre ORDER BY SUM(a.goles) DESC");

        var query = em.createQuery(jpql.toString());
        query.setParameter("clubId", clubId);
        if (equipoId != null) query.setParameter("equipoId", equipoId);
        if (temporada != null) query.setParameter("temporada", temporada);

        return mapToRankingDTO((List<Object[]>) query.getResultList());
    }

    public List<RankingEntryDTO> topAsistencias(Long clubId, Long equipoId, String temporada) {
        StringBuilder jpql = new StringBuilder("""
                SELECT j.id, j.nombre, j.apellidos, j.dorsal, CAST(j.posicion AS string), e.nombre, SUM(a.asistencias)
                FROM Alineacion a
                JOIN a.jugador j
                JOIN j.equipo e
                WHERE e.club.id = :clubId
                """);
        if (equipoId != null) jpql.append(" AND e.id = :equipoId");
        if (temporada != null) jpql.append(" AND a.partido.temporada = :temporada");
        jpql.append(" GROUP BY j.id, j.nombre, j.apellidos, j.dorsal, j.posicion, e.nombre ORDER BY SUM(a.asistencias) DESC");

        var query = em.createQuery(jpql.toString());
        query.setParameter("clubId", clubId);
        if (equipoId != null) query.setParameter("equipoId", equipoId);
        if (temporada != null) query.setParameter("temporada", temporada);

        return mapToRankingDTO((List<Object[]>) query.getResultList());
    }

    public List<RankingEntryDTO> topValoracion(Long clubId, Long equipoId, String temporada) {
        StringBuilder jpql = new StringBuilder("""
                SELECT j.id, j.nombre, j.apellidos, j.dorsal, CAST(j.posicion AS string), e.nombre, CAST(AVG(a.valoracion) * 100 AS long)
                FROM Alineacion a
                JOIN a.jugador j
                JOIN j.equipo e
                WHERE e.club.id = :clubId
                  AND a.valoracion IS NOT NULL
                """);
        if (equipoId != null) jpql.append(" AND e.id = :equipoId");
        if (temporada != null) jpql.append(" AND a.partido.temporada = :temporada");
        jpql.append(" GROUP BY j.id, j.nombre, j.apellidos, j.dorsal, j.posicion, e.nombre HAVING COUNT(a.id) >= 1 ORDER BY AVG(a.valoracion) DESC");

        var query = em.createQuery(jpql.toString());
        query.setParameter("clubId", clubId);
        if (equipoId != null) query.setParameter("equipoId", equipoId);
        if (temporada != null) query.setParameter("temporada", temporada);

        return mapToRankingDTO((List<Object[]>) query.getResultList());
    }

    @SuppressWarnings("unchecked")
    private List<RankingEntryDTO> mapToRankingDTO(List<Object[]> rows) {
        return rows.stream().map(row -> {
            Long jugadorId = row[0] != null ? ((Number) row[0]).longValue() : null;
            String nombre = (String) row[1];
            String apellidos = (String) row[2];
            Short dorsal = row[3] != null ? ((Number) row[3]).shortValue() : null;
            String posicion = (String) row[4];
            String equipoNombre = (String) row[5];
            Long total = row[6] != null ? ((Number) row[6]).longValue() : 0L;
            return new RankingEntryDTO(jugadorId, nombre, apellidos, dorsal, posicion, equipoNombre, total);
        }).toList();
    }
}