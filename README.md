
BASE DE DATOS 

CREATE DATABASE taller_login;
USE taller_login;

CREATE TABLE usuarios(
	id  INT AUTO_INCREMENT PRIMARY KEY,
    usuario  VARCHAR(50) NOT NULL UNIQUE,
    clave  VARCHAR(50) NOT NULL,
    nombre VARCHAR(100) NOT NULL
);

INSERT INTO usuarios(usuario,clave,nombre) VALUES ('admin','1234','Administrador');

select * from usuariossys_configusuarios







USE taller_login;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(10) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    sexo CHAR(1) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    email VARCHAR(100) NOT NULL,
    sueldo DOUBLE NOT NULL,
    activo BOOLEAN NOT NULL
);

INSERT INTO clientes (cedula, nombres, apellidos, fecha_nacimiento, sexo, direccion, email, sueldo, activo) VALUES
('1712345678', 'Selena Daniela', 'Torres Vega', '1990-03-15', 'F', 
'Av. 10 de Agosto N24-12', 'selena.torres@correo.com', 1500.50, TRUE),
('1723456789', 'Carlos Andrés', 'Mena Ruiz', '1985-11-02', 'M', 
'Calle Bolívar 345', 'carlos.mena@correo.com', 320.00, FALSE);
