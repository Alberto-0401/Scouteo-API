package com.scouteo.api.entity;

import com.scouteo.api.entity.enums.MotivoBaja;
import com.scouteo.api.entity.enums.TipoConvocatoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "convocatorias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Convocatoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partido_id", nullable = false)
    private Partido partido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_id", nullable = false)
    private Jugador jugador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoConvocatoria tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "motivo_baja", length = 25)
    private MotivoBaja motivoBaja;
}