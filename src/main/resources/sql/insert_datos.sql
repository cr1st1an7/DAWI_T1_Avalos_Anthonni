use academiadb;

-- ======================
-- Insertar Estudiantes
-- ======================
INSERT INTO estudiante (nombre, email, matricula) VALUES ('Juan Pérez', 'juan.perez@example.com', 'MAT001');
INSERT INTO estudiante (nombre, email, matricula) VALUES ('Ana Gómez', 'ana.gomez@example.com', 'MAT002');
INSERT INTO estudiante (nombre, email, matricula) VALUES ('Carlos Díaz', 'carlos.diaz@example.com', 'MAT003');
INSERT INTO estudiante (nombre, email, matricula) VALUES ('Lucía Fernández', 'lucia.fernandez@example.com', 'MAT004');
INSERT INTO estudiante (nombre, email, matricula) VALUES ('Miguel Torres', 'miguel.torres@example.com', 'MAT005');

-- ======================
-- Insertar Profesores
-- ======================
INSERT INTO profesor (nombre, email) VALUES ('Luis Rodríguez', 'luis.rodriguez@example.com');
INSERT INTO profesor (nombre, email) VALUES ('Sofía Ramírez', 'sofia.ramirez@example.com');
INSERT INTO profesor (nombre, email) VALUES ('Pedro Sánchez', 'pedro.sanchez@example.com');
INSERT INTO profesor (nombre, email) VALUES ('Carmen Salas', 'carmen.salas@example.com');
INSERT INTO profesor (nombre, email) VALUES ('Jorge Paredes', 'jorge.paredes@example.com');

-- ======================
-- Insertar Cursos
-- ======================
INSERT INTO curso (nombre, codigo, creditos) VALUES ('Matemáticas I', 'MAT101', 4);
INSERT INTO curso (nombre, codigo, creditos) VALUES ('Programación Java', 'INF202', 3);
INSERT INTO curso (nombre, codigo, creditos) VALUES ('Historia Universal', 'HIS303', 2);
INSERT INTO curso (nombre, codigo, creditos) VALUES ('Química General', 'QUI404', 4);
INSERT INTO curso (nombre, codigo, creditos) VALUES ('Inglés Básico', 'ING505', 3);

-- ================================
-- Insertar Relaciones Curso_Profesor
-- ================================
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (1, 1);
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (2, 2);
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (3, 3);
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (4, 4);
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (5, 5);
INSERT INTO curso_profesor (curso_id, profesor_id) VALUES (3, 1);

-- ================================
-- Insertar Relaciones Inscripción
-- ================================
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (1, 1, '2025-08-01', 'EN_PROGRESO');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (1, 2, '2025-08-02', 'EN_PROGRESO');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (1, 3, '2025-08-03', 'PLANIFICACION');

INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (2, 1, '2025-08-01', 'COMPLETADO');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (2, 2, '2025-08-02', 'EN_PROGRESO');

INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (3, 2, '2025-08-01', 'PLANIFICACION');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (3, 3, '2025-08-02', 'PLANIFICACION');

INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (4, 1, '2025-08-01', 'COMPLETADO');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (4, 3, '2025-08-02', 'EN_PROGRESO');
INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (4, 5, '2025-08-03', 'EN_PROGRESO');

INSERT INTO inscripcion (estudiante_id, curso_id, fecha_inscripcion, estado) VALUES (5, 5, '2025-08-01', 'EN_PROGRESO');