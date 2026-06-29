CREATE DATABASE IF NOT EXISTS cuenta_cobro;

USE cuenta_cobro;

CREATE TABLE IF NOT EXISTS productos(

idProducto INT AUTO_INCREMENT PRIMARY KEY,

nombre VARCHAR(80),

precio DOUBLE

);
INSERT INTO productos(nombre,precio) VALUES
('Overol',442000),
('Camibuso',39000),
('Capuchon sencillo',13000),
('Capuchon doble',16000),
('Bolsa para colar pintura',5000),
('Zapatones',9000);

CREATE TABLE IF NOT EXISTS cuenta_cobro(

idCuenta INT AUTO_INCREMENT PRIMARY KEY,

numeroCuenta VARCHAR(30),

fecha DATE,

cliente VARCHAR(100),

nit VARCHAR(30),

deudor VARCHAR(100),

cedula VARCHAR(30),

direccion VARCHAR(80),

ciudad VARCHAR(50),

total DOUBLE

);
CREATE TABLE IF NOT EXISTS detalle_cuenta(

idDetalle INT AUTO_INCREMENT PRIMARY KEY,

idCuenta INT,

idProducto INT,

cantidad INT,

precio DOUBLE,

subtotal DOUBLE,

FOREIGN KEY(idCuenta) REFERENCES cuenta_cobro(idCuenta),

FOREIGN KEY(idProducto) REFERENCES productos(idProducto)

);