package com.scouteo.api.repository;

import com.scouteo.api.entity.Usuario;
import com.scouteo.api.entity.enums.RolUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByEmailAndActivoTrue(String email);
    List<Usuario> findByClubIdAndActivoTrue(Long clubId);
    List<Usuario> findByClubIdAndRolAndActivoTrue(Long clubId, RolUsuario rol);
    boolean existsByEmail(String email);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM Usuario u WHERE u.club.id = :clubId")
    void deleteAllByClubId(@Param("clubId") Long clubId);
}