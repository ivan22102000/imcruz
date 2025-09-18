-- Script de ejemplo para base de datos de universidad

CREATE TABLE estudiante (
    id INT PRIMARY KEY,
    nombre VARCHAR(100),
    carrera VARCHAR(100)
);

CREATE TABLE profesor (
    id INT PRIMARY KEY,
    nombre VARCHAR(100),
    departamento VARCHAR(100)
);

CREATE TABLE materia (
    id INT PRIMARY KEY,
    nombre VARCHAR(100),
    profesor_id INT,
    FOREIGN KEY (profesor_id) REFERENCES profesor(id)
);
