package com.scouteo.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_medico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HistorialMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_id", nullable = false)
    private Jugador jugador;

    @Column(name = "tipo_lesion", length = 150, nullable = false)
    private String tipoLesion;

    @Column(name = "zona_afectada", length = 100)
    private String zonaAfectada;

    @Column(name = "fecha_lesion", nullable = false)
    private LocalDate fechaLesion;

    @Column(name = "fecha_recuperacion_est")
    private LocalDate fechaRecuperacionEst;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @Column(name = "dias_fuera", insertable = false, updatable = false)
    private Short diasFuera;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
