-- Creación de la base de datos
CREATE DATABASE empresa;

-- Uso la base de datos
USE empresa;

-- Creación de la tabla empleados
CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    dni VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(150) UNIQUE,
    telefono VARCHAR(20),
    puesto VARCHAR(100),
    salario DECIMAL(10,2),
    fecha_contratacion DATE,
    activo BOOLEAN DEFAULT TRUE
);

-- Inserción de datos de empleados
INSERT INTO empleados (nombre, apellido, dni, email, telefono, puesto, salario, fecha_contratacion)
VALUES
('Juan', 'Pérez', '12345678A', 'juan.perez@empresa.com', '600123456', 'Gerente', 3500.00, '2020-01-15'),
('María', 'Gómez', '87654321B', 'maria.gomez@empresa.com', '600654321', 'Administrativa', 1800.50, '2021-06-10'),
('Carlos', 'López', '11223344C', 'carlos.lopez@empresa.com', '600987654', 'Desarrollador', 2500.75, '2022-03-20'),
('Laura', 'Martínez', '22334455D', 'laura.martinez@empresa.com', '601111111', 'Marketing', 2100.00, '2021-02-14'),
('Pedro', 'Sánchez', '33445566E', 'pedro.sanchez@empresa.com', '602222222', 'Ventas', 1900.00, '2020-11-03'),
('Ana', 'Ruiz', '44556677F', 'ana.ruiz@empresa.com', '603333333', 'Recursos Humanos', 2300.00, '2019-09-25'),
('Luis', 'Fernández', '55667788G', 'luis.fernandez@empresa.com', '604444444', 'Contabilidad', 2400.00, '2018-07-12'),
('Sofía', 'Torres', '66778899H', 'sofia.torres@empresa.com', '605555555', 'Diseñadora', 2200.50, '2022-01-30'),
('Jorge', 'Ramírez', '77889900I', 'jorge.ramirez@empresa.com', '606666666', 'Soporte Técnico', 2000.75, '2023-05-18'),
('Elena', 'Navarro', '88990011J', 'elena.navarro@empresa.com', '607777777', 'Analista', 2600.00, '2021-08-09'),
('Miguel', 'Castro', '99001122K', 'miguel.castro@empresa.com', '608888888', 'Logística', 1950.00, '2020-04-22'),
('Carmen', 'Ortega', '10111213L', 'carmen.ortega@empresa.com', '609999999', 'Legal', 2800.00, '2017-12-01'),
('Diego', 'Vega', '12131415M', 'diego.vega@empresa.com', '610000000', 'Ingeniero', 3000.00, '2019-03-15');