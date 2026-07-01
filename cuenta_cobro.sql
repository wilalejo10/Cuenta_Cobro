-- ===========================================
-- CREAR BASE DE DATOS
-- ===========================================

DROP DATABASE IF EXISTS cuenta_cobro;

CREATE DATABASE cuenta_cobro;

USE cuenta_cobro;

-- ===========================================
-- TABLA PRODUCTOS
-- ===========================================

CREATE TABLE productos(

    idProducto INT AUTO_INCREMENT PRIMARY KEY,

    nombre VARCHAR(100) NOT NULL UNIQUE,

    precio DECIMAL(12,2) NOT NULL

);

-- ===========================================
-- TABLA CUENTA DE COBRO
-- ===========================================

CREATE TABLE cuenta_cobro(

    idCuenta INT AUTO_INCREMENT PRIMARY KEY,

    numeroCuenta VARCHAR(30) NOT NULL,

    fecha DATE NOT NULL,

    cliente VARCHAR(100) NOT NULL,

    nit VARCHAR(30) NOT NULL,

    deudor VARCHAR(100) NOT NULL,

    cedula VARCHAR(30) NOT NULL,

    direccion VARCHAR(100) NOT NULL,

    ciudad VARCHAR(60) NOT NULL,

    total DECIMAL(12,2) NOT NULL

);

-- ===========================================
-- TABLA DETALLE
-- ===========================================

CREATE TABLE detalle_cuenta(

    idDetalle INT AUTO_INCREMENT PRIMARY KEY,

    idCuenta INT NOT NULL,

    idProducto INT NOT NULL,

    cantidad INT NOT NULL,

    precio DECIMAL(12,2) NOT NULL,

    subtotal DECIMAL(12,2) NOT NULL,

    CONSTRAINT fk_cuenta
        FOREIGN KEY(idCuenta)
        REFERENCES cuenta_cobro(idCuenta)
        ON DELETE CASCADE,

    CONSTRAINT fk_producto
        FOREIGN KEY(idProducto)
        REFERENCES productos(idProducto)

);

-- ===========================================
-- INSERTAR PRODUCTOS
-- ===========================================

INSERT INTO productos(nombre,precio) VALUES
('Overol',442000),
('Camibuso',39000),
('Capuchon sencillo',13000),
('Capuchon doble',16000),
('Bolsa para colar pintura',5000),
('Zapatones',9000);

-- ===========================================
-- CONSULTAR PRODUCTOS
-- ===========================================

SELECT * FROM productos;