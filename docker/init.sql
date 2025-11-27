-- En API/docker/init.sql

-- Eliminar tablas si existen para empezar limpio
DROP TABLE IF EXISTS tareas;
DROP TABLE IF EXISTS proyectos;
DROP TABLE IF EXISTS miembros;
DROP TABLE IF EXISTS estados;
DROP TABLE IF EXISTS roles;

---------------------------------------
-- 1. Tabla ROLES (Catálogo de roles)
---------------------------------------
CREATE TABLE roles (
    rol_id SERIAL PRIMARY KEY,
    nombre VARCHAR(50) UNIQUE NOT NULL
);

-- Datos iniciales para roles
INSERT INTO roles (nombre) VALUES 
('Administrador'),
('Jefe de Proyecto'),
('Desarrollador'),
('Tester');

---------------------------------------
-- 2. Tabla ESTADOS (Catálogo de estados de tarea)
---------------------------------------
CREATE TABLE estados (
    estado_id SERIAL PRIMARY KEY,
    nombre VARCHAR(50) UNIQUE NOT NULL
);

-- Datos iniciales para estados
INSERT INTO estados (nombre) VALUES 
('Pendiente'),
('En Progreso'),
('Revisión'),
('Completada');

---------------------------------------
-- 3. Tabla MIEMBROS
---------------------------------------
CREATE TABLE miembros (
    miembro_id SERIAL PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    contrasena_hash VARCHAR(255) NOT NULL,
    fecha_registro TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    rol_id INTEGER REFERENCES roles(rol_id)
);

-- Datos iniciales para miembros
-- NOTA: La contraseña hash aquí es solo un ejemplo ficticio
INSERT INTO miembros (email, nombre, contrasena_hash, rol_id) VALUES 
('lider@ejemplo.com', 'Líder General', 'hash_lider_12345', 2), -- Jefe de Proyecto
('dev1@ejemplo.com', 'Desarrollador Uno', 'hash_dev1_54321', 3), -- Desarrollador
('tester@ejemplo.com', 'Tester Principal', 'hash_tester_98765', 4); -- Tester

---------------------------------------
-- 4. Tabla PROYECTOS
---------------------------------------
CREATE TABLE proyectos (
    proyecto_id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    fecha_inicio DATE NOT NULL,
    fecha_fin_estimada DATE,
    lider_id INTEGER REFERENCES miembros(miembro_id)
);

-- Datos iniciales para proyectos
INSERT INTO proyectos (nombre, descripcion, fecha_inicio, fecha_fin_estimada, lider_id) VALUES 
('Plataforma Web 3.0', 'Desarrollo de la nueva generación de la plataforma de gestión.', '2025-01-15', '2025-08-30', 1);

---------------------------------------
-- 5. Tabla TAREAS
---------------------------------------
CREATE TABLE tareas (
    tarea_id SERIAL PRIMARY KEY,
    proyecto_id INTEGER REFERENCES proyectos(proyecto_id),
    titulo VARCHAR(150) NOT NULL,
    descripcion TEXT,
    fecha_vencimiento DATE,
    estado_id INTEGER REFERENCES estados(estado_id),
    asignado_a INTEGER REFERENCES miembros(miembro_id)
);

-- Datos iniciales para tareas (asumiendo que el proyecto_id es 1)
INSERT INTO tareas (proyecto_id, titulo, descripcion, fecha_vencimiento, estado_id, asignado_a) VALUES 
(1, 'Configurar entorno de Spring Boot', 'Crear el proyecto Java con todas las dependencias.', '2025-01-20', 4, 2),    -- Completada, Asignado a Dev1
(1, 'Diseñar modelo de datos', 'Revisar las relaciones entre las 5 tablas.', '2025-01-25', 2, 1),       -- En Progreso, Asignado a Líder
(1, 'Implementar CRUD de Roles', 'Crear Controller, Service y Repository para Roles.', '2025-01-30', 1, 2);    -- Pendiente, Asignado a Dev1