package com.scouteo.api.entity;

import com.scouteo.api.entity.enums.TipoEvento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "eventos_partido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventoPartido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partido_id", nullable = false)
    private Partido partido;

    private Short minuto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private TipoEvento tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_2_id")
    private Jugador jugador2;

    @Column(columnDefinition = "TEXT")
    private String descripcion;
}