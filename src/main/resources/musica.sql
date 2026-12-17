-- 1. Creación de la base de datos con soporte completo para emojis y tildes
DROP DATABASE IF EXISTS streaming_musical;
CREATE DATABASE streaming_musical
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE streaming_musical;

-- 2. Tabla: usuarios
CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          email VARCHAR(120) NOT NULL UNIQUE,
                          plan_suscripcion ENUM('FREE', 'PREMIUM', 'ESTUDIANTE') NOT NULL DEFAULT 'FREE',
                          fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          activo BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

-- 3. Tabla: artistas
CREATE TABLE artistas (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre_artistico VARCHAR(100) NOT NULL,
                          pais_origen VARCHAR(60),
                          genero_principal VARCHAR(50) NOT NULL,
                          oyentes_mensuales INT NOT NULL DEFAULT 0,
                          verificado BOOLEAN NOT NULL DEFAULT FALSE
) ENGINE=InnoDB;

-- 4. Tabla: canciones (Relación N:1 con artistas)
CREATE TABLE canciones (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           titulo VARCHAR(150) NOT NULL,
                           duracion_segundos INT NOT NULL,
                           fecha_lanzamiento DATE,
                           explicita BOOLEAN NOT NULL DEFAULT FALSE,
                           artista_id BIGINT NOT NULL,
                           CONSTRAINT fk_cancion_artista
                               FOREIGN KEY (artista_id) REFERENCES artistas(id)
                                   ON DELETE RESTRICT
                                   ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 5. Tabla: reproducciones (Relación N:1 con usuarios y N:1 con canciones)
CREATE TABLE reproducciones (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                usuario_id BIGINT NOT NULL,
                                cancion_id BIGINT NOT NULL,
                                fecha_reproduccion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                segundos_escuchados INT NOT NULL,
                                dispositivo VARCHAR(30) DEFAULT 'MOVIL',
                                CONSTRAINT fk_reproduccion_usuario
                                    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
                                        ON DELETE CASCADE
                                        ON UPDATE CASCADE,
                                CONSTRAINT fk_reproduccion_cancion
                                    FOREIGN KEY (cancion_id) REFERENCES canciones(id)
                                        ON DELETE CASCADE
                                        ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ============================================================================
-- DATOS DE PRUEBA (Seed Data)
-- ============================================================================

INSERT INTO usuarios (username, email, plan_suscripcion, activo) VALUES
                                                                     ('laura_g', 'laura@ejemplo.com', 'ESTUDIANTE', TRUE),
                                                                     ('carlos_dev', 'carlos@ejemplo.com', 'PREMIUM', TRUE),
                                                                     ('marta_99', 'marta@ejemplo.com', 'FREE', TRUE),
                                                                     ('alex_gamer', 'alex@ejemplo.com', 'ESTUDIANTE', FALSE);

INSERT INTO artistas (nombre_artistico, pais_origen, genero_principal, oyentes_mensuales, verificado) VALUES
                                                                                                          ('Rosalía', 'España', 'Pop Urbano', 32000000, TRUE),
                                                                                                          ('Quevedo', 'España', 'Reggaeton', 28500000, TRUE),
                                                                                                          ('Daft Punk', 'Francia', 'Electrónica', 21000000, TRUE),
                                                                                                          ('Arde Bogotá', 'España', 'Rock Alternativo', 1400000, TRUE);

INSERT INTO canciones (titulo, duracion_segundos, fecha_lanzamiento, explicita, artista_id) VALUES
                                                                                                ('DESPECHÁ', 157, '2022-07-28', FALSE, 1),
                                                                                                ('SAOKO', 137, '2022-02-04', TRUE, 1),
                                                                                                ('Columbia', 186, '2023-07-07', FALSE, 2),
                                                                                                ('Get Lucky', 248, '2013-04-19', FALSE, 3),
                                                                                                ('Instant Crush', 337, '2013-05-17', FALSE, 3),
                                                                                                ('Los Perros', 228, '2023-03-10', FALSE, 4);

INSERT INTO reproducciones (usuario_id, cancion_id, fecha_reproduccion, segundos_escuchados, dispositivo) VALUES
                                                                                                              (1, 1, '2026-12-10 10:15:00', 157, 'MOVIL'),
                                                                                                              (1, 6, '2026-12-10 10:18:30', 228, 'MOVIL'),
                                                                                                              (2, 4, '2026-12-11 18:40:00', 248, 'ESCRITORIO'),
                                                                                                              (2, 5, '2026-12-11 18:45:00', 300, 'ESCRITORIO'),
                                                                                                              (3, 3, '2026-12-12 09:05:00', 45, 'MOVIL'),
                                                                                                              (1, 3, '2026-12-14 21:20:00', 186, 'SMART_TV'),
                                                                                                              (4, 2, '2026-12-15 14:10:00', 137, 'WEB');