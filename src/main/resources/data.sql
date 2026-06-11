-- Script de inicialización de datos para PostgreSQL

-- Insertar departamentos
INSERT INTO departamentos (nombre, ubicacion) VALUES ('Sistemas', 'Edificio A - Piso 3');
INSERT INTO departamentos (nombre, ubicacion) VALUES ('Recursos Humanos', 'Edificio B - Piso 2');

-- Insertar empleados (asumiendo IDs 1 y 2 para departamentos)
INSERT INTO empleados (nombre, apellido, email, salario, fecha_ingreso, departamento_id) 
VALUES ('Juan', 'Pérez', 'juan.perez@empresa.com', 45000.00, '2024-01-15', 1);

INSERT INTO empleados (nombre, apellido, email, salario, fecha_ingreso, departamento_id) 
VALUES ('María', 'García', 'maria.garcia@empresa.com', 42000.00, '2024-02-20', 2);

INSERT INTO empleados (nombre, apellido, email, salario, fecha_ingreso, departamento_id) 
VALUES ('Carlos', 'López', 'carlos.lopez@empresa.com', 48000.00, '2023-11-10', 1);
