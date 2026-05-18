package com.scouteo.api.repository;

import com.scouteo.api.entity.Configuracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface ConfiguracionRepository extends JpaRepository<Configuracion, Long> {
    Optional<Configuracion> findByClubId(Long clubId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM Configuracion c WHERE c.club.id = :clubId")
    void deleteByClubId(@Param("clubId") Long clubId);
}