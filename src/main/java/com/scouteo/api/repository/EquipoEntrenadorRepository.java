package com.scouteo.api.repository;

import com.scouteo.api.entity.EquipoEntrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipoEntrenadorRepository extends JpaRepository<EquipoEntrenador, Long> {

    List<EquipoEntrenador> findByUsuarioIdAndActivoTrue(Long usuarioId);

    List<EquipoEntrenador> findByEquipoIdAndActivoTrue(Long equipoId);

    Optional<EquipoEntrenador> findByEquipoIdAndUsuarioIdAndActivoTrue(Long equipoId, Long usuarioId);

    @Query("SELECT ee.equipo.id FROM EquipoEntrenador ee WHERE ee.usuario.id = :usuarioId AND ee.activo = true")
    List<Long> findEquipoIdsByUsuarioId(@Param("usuarioId") Long usuarioId);

    @Transactional
    void deleteByEquipoIdAndUsuarioId(Long equipoId, Long usuarioId);
}