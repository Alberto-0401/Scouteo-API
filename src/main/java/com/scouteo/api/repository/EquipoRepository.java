package com.scouteo.api.repository;

import com.scouteo.api.entity.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByClubIdAndActivoTrue(Long clubId);
    List<Equipo> findByClubId(Long clubId);
    Optional<Equipo> findByIdAndClubId(Long id, Long clubId);
}