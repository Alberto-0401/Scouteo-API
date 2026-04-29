package com.scouteo.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "permisos_usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PermisoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 100)
    private String modulo;

    @Column(name = "puede_ver")
    private Short puedeVer = 0;

    @Column(name = "puede_crear")
    private Short puedeCrear = 0;

    @Column(name = "puede_editar")
    private Short puedeEditar = 0;

    @Column(name = "puede_eliminar")
    private Short puedeEliminar = 0;
}