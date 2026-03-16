package com.scouteo.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "configuracion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Configuracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_config")
    private Long idConfig;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id", nullable = false)
    private Club club;

    @Column(name = "nombre_club", length = 150)
    private String nombreClub;

    @Column(length = 100)
    private String localidad;

    @Column(length = 150)
    private String presidente;

    @Column(length = 150)
    private String email;

    @Column(length = 30)
    private String telefono;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] escudo;

    @Column(name = "temporada_actual", length = 20)
    private String temporadaActual;
}