CREATE DATABASE IF NOT EXISTS new_generation_mfl;
USE new_generation_mfl;

CREATE TABLE IF NOT EXISTS usuarios (
                                        id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                                        username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    puntos INT NOT NULL DEFAULT 0,
    rol ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER'
    );

CREATE TABLE IF NOT EXISTS partidas (
                                        id_partida INT AUTO_INCREMENT PRIMARY KEY,
                                        jugador1_id INT NOT NULL,
                                        jugador2_id INT NOT NULL,
                                        ganador_id INT NULL,
                                        fecha_partida TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                        CONSTRAINT fk_partidas_jugador1
                                        FOREIGN KEY (jugador1_id)
    REFERENCES usuarios(id_usuario)
    ON DELETE CASCADE,

    CONSTRAINT fk_partidas_jugador2
    FOREIGN KEY (jugador2_id)
    REFERENCES usuarios(id_usuario)
    ON DELETE CASCADE,

    CONSTRAINT fk_partidas_ganador
    FOREIGN KEY (ganador_id)
    REFERENCES usuarios(id_usuario)
    ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS movimientos (
                                           id_movimiento INT AUTO_INCREMENT PRIMARY KEY,
                                           partida_id INT NOT NULL,
                                           jugador_id INT NOT NULL,
                                           posicion_x INT NOT NULL,
                                           posicion_y INT NOT NULL,
                                           turno INT NOT NULL,

                                           CONSTRAINT fk_movimientos_partida
                                           FOREIGN KEY (partida_id)
    REFERENCES partidas(id_partida)
    ON DELETE CASCADE,

    CONSTRAINT fk_movimientos_jugador
    FOREIGN KEY (jugador_id)
    REFERENCES usuarios(id_usuario)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS resultados (
                                          id_resultado INT AUTO_INCREMENT PRIMARY KEY,
                                          partida_id INT NOT NULL,
                                          jugador_id INT NOT NULL,
                                          resultado ENUM('VICTORIA', 'DERROTA') NOT NULL,
    puntos_modificados INT NOT NULL,

    CONSTRAINT fk_resultados_partida
    FOREIGN KEY (partida_id)
    REFERENCES partidas(id_partida)
    ON DELETE CASCADE,

    CONSTRAINT fk_resultados_jugador
    FOREIGN KEY (jugador_id)
    REFERENCES usuarios(id_usuario)
    ON DELETE CASCADE
    );

ALTER TABLE usuarios
    ADD COLUMN IF NOT EXISTS rol ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER';

INSERT INTO usuarios (username, password_hash, email, fecha_nacimiento, puntos, rol)
VALUES (
           'admin',
           'JAvlGPq9JyTdtvBO6x2llnRI1+gxWIyPqCKAn3THIKk=',
           'admin@newgeneration.com',
           '2000-01-01',
           0,
           'ADMIN'
       )
    ON DUPLICATE KEY UPDATE
                         password_hash = 'JAvlGPq9JyTdtvBO6x2llnRI1+gxWIyPqCKAn3THIKk=',
                         rol = 'ADMIN';

SELECT username, password_hash, rol
FROM usuarios
WHERE username = 'admin';