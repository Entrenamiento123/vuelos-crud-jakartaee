CREATE DATABASE IF NOT EXISTS bd_vuelos
DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE bd_vuelos;

CREATE TABLE companias (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(50)
) ENGINE=InnoDB;

CREATE TABLE aviones (
id INT AUTO_INCREMENT PRIMARY KEY,
modelo VARCHAR(50),
id_compania INT,
FOREIGN KEY(id_compania) REFERENCES companias(id)
) ENGINE=InnoDB;

CREATE TABLE aeropuertos (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(50),
ciudad VARCHAR(50)
) ENGINE=InnoDB;

CREATE TABLE terminales (
id INT AUTO_INCREMENT PRIMARY KEY,
numero INT,
id_aeropuerto INT,
FOREIGN KEY(id_aeropuerto) REFERENCES aeropuertos(id)
) ENGINE=InnoDB;

CREATE TABLE puertas (
id INT AUTO_INCREMENT PRIMARY KEY,
codigo VARCHAR(10),
id_terminal INT,
FOREIGN KEY(id_terminal) REFERENCES terminales(id)
) ENGINE=InnoDB;

CREATE TABLE vuelos (
id INT AUTO_INCREMENT PRIMARY KEY,
codigo_vuelo VARCHAR(10),
id_avion INT,
id_origen INT,
id_destino INT,
id_puerta INT,
hora_salida DATETIME,
hora_llegada DATETIME,
FOREIGN KEY(id_avion) REFERENCES aviones(id),
FOREIGN KEY(id_origen) REFERENCES aeropuertos(id),
FOREIGN KEY(id_destino) REFERENCES aeropuertos(id),
FOREIGN KEY(id_puerta) REFERENCES puertas(id)
) ENGINE=InnoDB;

INSERT INTO companias (nombre) VALUES
('Iberia'),
('Ryanair'),
('Vueling'),
('Air Europa');

INSERT INTO aviones (modelo, id_compania) VALUES
('Airbus A320', 1),
('Boeing 737', 2),
('Airbus A319', 3),
('Boeing 787', 4);

INSERT INTO aeropuertos (nombre, ciudad) VALUES
('Barajas', 'Madrid'),
('El Prat', 'Barcelona'),
('Manises', 'Valencia'),
('San Pablo', 'Sevilla');

INSERT INTO terminales (numero, id_aeropuerto) VALUES
(4, 1),
(1, 2),
(1, 3),
(1, 4);

INSERT INTO puertas (codigo, id_terminal) VALUES
('H12', 1),
('B23', 2),
('C10', 3),
('A5', 4);

INSERT INTO vuelos (codigo_vuelo, id_avion, id_origen, id_destino, id_puerta, hora_salida, hora_llegada) VALUES
('IB3012', 1, 1, 2, 1, '2026-03-01 10:00:00', '2026-03-01 11:15:00'),
('RY8899', 2, 2, 1, 2, '2026-03-01 18:30:00', '2026-03-01 19:45:00'),
('VU1022', 3, 2, 3, 2, '2026-03-02 08:00:00', '2026-03-02 09:00:00'),
('AE4055', 4, 1, 4, 1, '2026-03-02 12:30:00', '2026-03-02 13:40:00'),
('IB3020', 1, 1, 3, 1, '2026-03-03 07:15:00', '2026-03-03 08:20:00'),
('RY9011', 2, 4, 2, 4, '2026-03-03 16:00:00', '2026-03-03 17:35:00'),
('VU1023', 3, 3, 2, 3, '2026-03-04 09:30:00', '2026-03-04 10:30:00'),
('AE4056', 4, 4, 1, 4, '2026-03-04 14:00:00', '2026-03-04 15:10:00'),
('IB3021', 1, 2, 1, 2, '2026-03-05 20:00:00', '2026-03-05 21:15:00'),
('RY9012', 2, 3, 4, 3, '2026-03-06 11:45:00', '2026-03-06 12:55:00');

CREATE OR REPLACE VIEW vista_vuelos AS
SELECT
v.id AS id_vuelo,
v.codigo_vuelo,
c.nombre AS compania,
a.modelo AS avion,
o.ciudad AS ciudad_origen,
o.nombre AS aeropuerto_origen,
d.ciudad AS ciudad_destino,
d.nombre AS aeropuerto_destino,
t.numero AS terminal,
p.codigo AS puerta,
v.hora_salida,
v.hora_llegada
FROM vuelos v
JOIN aviones a ON v.id_avion = a.id
JOIN companias c ON a.id_compania = c.id
JOIN aeropuertos o ON v.id_origen = o.id
JOIN aeropuertos d ON v.id_destino = d.id
JOIN puertas p ON v.id_puerta = p.id
JOIN terminales t ON p.id_terminal = t.id;