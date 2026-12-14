-- Sistema academico con login y notas
-- MySQL 8.0.16 o posterior (restricciones CHECK)
CREATE DATABASE IF NOT EXISTS instituto;
USE instituto;

CREATE TABLE IF NOT EXISTS estudiantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    carrera VARCHAR(50) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(4,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(60) NOT NULL,
    creditos INT NOT NULL,
    horas INT NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL)
        OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

CREATE TABLE IF NOT EXISTS notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
    asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
    FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

-- Datos ficticios
INSERT IGNORE INTO estudiantes (id, nombre, apellido, carrera, edad, promedio) VALUES
    (1, 'Ana', 'Torres', 'Desarrollo de Software', 20, 8.75),
    (2, 'Luis', 'Perez', 'Desarrollo de Software', 21, 7.90);

INSERT IGNORE INTO asignaturas (id, codigo, nombre, creditos, horas) VALUES
    (1, 'POO-01', 'Programacion Orientada a Objetos', 4, 64),
    (2, 'BD-01', 'Base de Datos', 4, 64);

-- Cuentas de prueba (SHA2 es didactico, no usar en produccion)
INSERT IGNORE INTO usuarios (usuario, contrasena, perfil, estudiante_id) VALUES
    ('ana', SHA2('ana123',256), 'ESTUDIANTE', 1),
    ('luis', SHA2('luis123',256), 'ESTUDIANTE', 2),
    ('profesor', SHA2('profe123',256), 'PROFESOR', NULL);

SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
