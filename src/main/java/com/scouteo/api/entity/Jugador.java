package com.scouteo.api.entity;

import com.scouteo.api.entity.enums.EstadoJugador;
import com.scouteo.api.entity.enums.PiernaDominante;
import com.scouteo.api.entity.enums.PosicionJugador;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "jugadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_id", nullable = false)
    private Equipo equipo;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 150)
    private String apellidos;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    private Short dorsal;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private PosicionJugador posicion;

    @Enumerated(EnumType.STRING)
    @Column(name = "pierna_dominante", length = 15)
    private PiernaDominante piernaDominante;

    @Column(name = "altura_cm")
    private Short alturaCm;

    @Column(name = "peso_kg", precision = 5, scale = 2)
    private BigDecimal pesoKg;

    @Column(name = "foto_url", length = 500)
    private String fotoUrl;

    @Column(name = "contacto_emergencia", length = 150)
    private String contactoEmergencia;

    @Column(name = "telefono_emergencia", length = 30)
    private String telefonoEmergencia;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private EstadoJugador estado = EstadoJugador.activo;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}