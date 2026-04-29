-- ============================================================
-- Scouteo - Esquema PostgreSQL para Supabase
-- Ejecutar en: Supabase > SQL Editor
-- ============================================================

CREATE TABLE clubes (
    id          BIGSERIAL PRIMARY KEY,
    nombre      VARCHAR(150) NOT NULL,
    ciudad      VARCHAR(100),
    escudo_url  VARCHAR(500),
    color_principal   VARCHAR(20),
    color_secundario  VARCHAR(20),
    activo      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP
);

CREATE TABLE usuarios (
    id                  BIGSERIAL PRIMARY KEY,
    club_id             BIGINT NOT NULL REFERENCES clubes(id),
    creado_por          BIGINT REFERENCES usuarios(id),
    fecha_creacion_por  TIMESTAMP,
    email               VARCHAR(200) NOT NULL UNIQUE,
    password_hash       VARCHAR(255) NOT NULL,
    rol                 VARCHAR(20)  NOT NULL,
    nombre              VARCHAR(100) NOT NULL,
    apellidos           VARCHAR(150),
    telefono            VARCHAR(30),
    foto_url            VARCHAR(500),
    activo              BOOLEAN NOT NULL DEFAULT TRUE,
    ultimo_acceso       TIMESTAMP,
    created_at          TIMESTAMP,
    updated_at          TIMESTAMP
);

CREATE TABLE equipos (
    id          BIGSERIAL PRIMARY KEY,
    club_id     BIGINT NOT NULL REFERENCES clubes(id),
    nombre      VARCHAR(150) NOT NULL,
    categoria   VARCHAR(30)  NOT NULL,
    temporada   VARCHAR(20),
    campo       VARCHAR(200),
    escudo_url  VARCHAR(500),
    activo      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP,
    updated_at  TIMESTAMP
);

CREATE TABLE equipos_entrenadores (
    id          BIGSERIAL PRIMARY KEY,
    equipo_id   BIGINT NOT NULL REFERENCES equipos(id),
    usuario_id  BIGINT NOT NULL REFERENCES usuarios(id),
    rol_staff   VARCHAR(50),
    activo      BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE jugadores (
    id                    BIGSERIAL PRIMARY KEY,
    usuario_id            BIGINT REFERENCES usuarios(id),
    equipo_id             BIGINT NOT NULL REFERENCES equipos(id),
    nombre                VARCHAR(100) NOT NULL,
    apellidos             VARCHAR(150),
    fecha_nacimiento      DATE,
    dorsal                SMALLINT,
    posicion              VARCHAR(30),
    pierna_dominante      VARCHAR(15),
    altura_cm             SMALLINT,
    peso_kg               NUMERIC(5,2),
    foto_url              VARCHAR(500),
    contacto_emergencia   VARCHAR(150),
    telefono_emergencia   VARCHAR(30),
    fecha_alta            DATE,
    estado                VARCHAR(15) NOT NULL DEFAULT 'activo',
    observaciones         TEXT,
    created_at            TIMESTAMP,
    updated_at            TIMESTAMP
);

CREATE TABLE partidos (
    id              BIGSERIAL PRIMARY KEY,
    equipo_id       BIGINT NOT NULL REFERENCES equipos(id),
    fecha_hora      TIMESTAMP NOT NULL,
    rival           VARCHAR(150) NOT NULL,
    tipo            VARCHAR(15) NOT NULL,
    campo           VARCHAR(200),
    superficie      VARCHAR(20),
    competicion     VARCHAR(100),
    temporada       VARCHAR(20),
    formacion       VARCHAR(20),
    goles_favor     SMALLINT NOT NULL DEFAULT 0,
    goles_contra    SMALLINT NOT NULL DEFAULT 0,
    resultado       VARCHAR(10) GENERATED ALWAYS AS (
                        CASE
                            WHEN goles_favor > goles_contra THEN 'victoria'
                            WHEN goles_favor = goles_contra THEN 'empate'
                            ELSE 'derrota'
                        END
                    ) STORED,
    posesion_pct    SMALLINT,
    tiros_totales   SMALLINT,
    tiros_a_puerta  SMALLINT,
    corners         SMALLINT,
    faltas          SMALLINT,
    notas           TEXT,
    created_at      TIMESTAMP,
    updated_at      TIMESTAMP
);

CREATE TABLE convocatorias (
    id          BIGSERIAL PRIMARY KEY,
    partido_id  BIGINT NOT NULL REFERENCES partidos(id),
    jugador_id  BIGINT NOT NULL REFERENCES jugadores(id),
    tipo        VARCHAR(20) NOT NULL,
    motivo_baja VARCHAR(25)
);

CREATE TABLE alineaciones (
    id                  BIGSERIAL PRIMARY KEY,
    partido_id          BIGINT NOT NULL REFERENCES partidos(id),
    jugador_id          BIGINT NOT NULL REFERENCES jugadores(id),
    minuto_entrada      SMALLINT NOT NULL DEFAULT 0,
    minuto_salida       SMALLINT NOT NULL DEFAULT 90,
    minutos_jugados     SMALLINT GENERATED ALWAYS AS (minuto_salida - minuto_entrada) STORED,
    posicion_partido    VARCHAR(30),
    goles               SMALLINT NOT NULL DEFAULT 0,
    asistencias         SMALLINT NOT NULL DEFAULT 0,
    tarjetas_amarillas  SMALLINT NOT NULL DEFAULT 0,
    tarjetas_rojas      SMALLINT NOT NULL DEFAULT 0,
    paradas             SMALLINT NOT NULL DEFAULT 0,
    goles_encajados     SMALLINT NOT NULL DEFAULT 0,
    porteria_cero       BOOLEAN DEFAULT FALSE,
    valoracion          NUMERIC(4,2),
    nota_entrenador     TEXT
);

CREATE TABLE entrenamientos (
    id           BIGSERIAL PRIMARY KEY,
    equipo_id    BIGINT NOT NULL REFERENCES equipos(id),
    fecha_hora   TIMESTAMP NOT NULL,
    duracion_min SMALLINT,
    tipo         VARCHAR(80),
    intensidad   VARCHAR(20),
    objetivos    TEXT,
    observaciones TEXT,
    created_at   TIMESTAMP
);

CREATE TABLE asistencia_entrenamientos (
    id                BIGSERIAL PRIMARY KEY,
    entrenamiento_id  BIGINT NOT NULL REFERENCES entrenamientos(id),
    jugador_id        BIGINT NOT NULL REFERENCES jugadores(id),
    estado            VARCHAR(30) NOT NULL DEFAULT 'asistio',
    motivo            VARCHAR(255)
);

CREATE TABLE eventos_partido (
    id           BIGSERIAL PRIMARY KEY,
    partido_id   BIGINT NOT NULL REFERENCES partidos(id),
    minuto       SMALLINT,
    tipo         VARCHAR(25) NOT NULL,
    jugador_id   BIGINT REFERENCES jugadores(id),
    jugador_2_id BIGINT REFERENCES jugadores(id),
    descripcion  TEXT
);

CREATE TABLE historial_medico (
    id                      BIGSERIAL PRIMARY KEY,
    jugador_id              BIGINT NOT NULL REFERENCES jugadores(id),
    tipo_lesion             VARCHAR(150) NOT NULL,
    zona_afectada           VARCHAR(100),
    fecha_lesion            DATE NOT NULL,
    fecha_recuperacion_est  DATE,
    fecha_alta              DATE,
    dias_fuera              SMALLINT GENERATED ALWAYS AS (
                                CASE WHEN fecha_alta IS NOT NULL
                                     THEN (fecha_alta - fecha_lesion)::SMALLINT
                                     ELSE NULL
                                END
                            ) STORED,
    observaciones           TEXT,
    created_at              TIMESTAMP
);

CREATE TABLE objetivos (
    id           BIGSERIAL PRIMARY KEY,
    equipo_id    BIGINT REFERENCES equipos(id),
    jugador_id   BIGINT REFERENCES jugadores(id),
    descripcion  VARCHAR(500) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_limite DATE,
    prioridad    VARCHAR(50),
    estado       VARCHAR(50),
    progreso_pct INTEGER,
    observaciones TEXT,
    created_at   TIMESTAMP,
    updated_at   TIMESTAMP
);

CREATE TABLE permisos_usuario (
    id          BIGSERIAL PRIMARY KEY,
    usuario_id  BIGINT NOT NULL REFERENCES usuarios(id),
    permiso     VARCHAR(100) NOT NULL,
    activo      BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE configuracion (
    id_config        BIGSERIAL PRIMARY KEY,
    club_id          BIGINT NOT NULL REFERENCES clubes(id),
    nombre_club      VARCHAR(150),
    localidad        VARCHAR(100),
    presidente       VARCHAR(150),
    email            VARCHAR(150),
    telefono         VARCHAR(30),
    escudo           BYTEA,
    temporada_actual VARCHAR(20)
);
