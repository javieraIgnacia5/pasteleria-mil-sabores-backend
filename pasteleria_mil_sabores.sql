-- BASE DE DATOS PASTELERÍA MIL SABORES

CREATE DATABASE IF NOT EXISTS pasteleria_mil_sabores;

USE pasteleria_mil_sabores;

-- TABLA USUARIO
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL
);

-- TABLA CATEGORIA
CREATE TABLE IF NOT EXISTS categoria (
    id_categoria BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

-- TABLA PRODUCTO
CREATE TABLE IF NOT EXISTS producto (
    id_producto BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    imagen VARCHAR(255),
    id_categoria BIGINT NOT NULL,
    FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria)
);

-- TABLA BOLETA
CREATE TABLE IF NOT EXISTS boleta (
    id_boleta BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME NOT NULL,
    total DECIMAL(12,2) NOT NULL,
    id_usuario BIGINT NOT NULL,
    FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
);

-- TABLA DETALLE BOLETA
CREATE TABLE IF NOT EXISTS detalle_boleta (
    id_detalle BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_boleta BIGINT NOT NULL,
    id_producto BIGINT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (id_boleta)
        REFERENCES boleta(id_boleta),
    FOREIGN KEY (id_producto)
        REFERENCES producto(id_producto)
);

-- ==========================================
-- CATEGORÍAS DEL CATÁLOGO
-- ==========================================
INSERT INTO categoria (nombre)
SELECT 'Tortas' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Tortas');

INSERT INTO categoria (nombre)
SELECT 'Galletas' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Galletas');

INSERT INTO categoria (nombre)
SELECT 'Postres' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Postres');

INSERT INTO categoria (nombre)
SELECT 'Macarons' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Macarons');

INSERT INTO categoria (nombre)
SELECT 'Croissants' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Croissants');

INSERT INTO categoria (nombre)
SELECT 'Cupcakes' WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Cupcakes');

-- ==========================================
-- PRODUCTOS DEL CATÁLOGO (14 PRODUCTOS)
-- ==========================================

-- 1. Torta de Chocolate
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Torta de Chocolate', 'Bizcocho húmedo de cacao con relleno y cobertura artesanal de chocolate.', 15000, 12, '/images/imagestortachocolate.jpg', id_categoria
FROM categoria WHERE nombre = 'Tortas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Torta de Chocolate') LIMIT 1;

-- 2. Torta de Frutas
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Torta de Frutas', 'Torta esponjosa con crema pastelera suave y selección de frutas frescas.', 18000, 10, '/images/torta_frutas.jpg', id_categoria
FROM categoria WHERE nombre = 'Tortas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Torta de Frutas') LIMIT 1;

-- 3. Brownie de Chocolate
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Brownie de Chocolate', 'Brownie artesanal intenso en cacao con centro húmedo.', 12000, 15, '/images/brownie_chocolate.jpg', id_categoria
FROM categoria WHERE nombre = 'Postres'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Brownie de Chocolate') LIMIT 1;

-- 4. Cheesecake sin Azúcar
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Cheesecake sin Azúcar', 'Cheesecake cremoso endulzado naturalmente sobre base crocante.', 16000, 8, '/images/cheescacke_sinazucar.jpg', id_categoria
FROM categoria WHERE nombre = 'Postres'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Cheesecake sin Azúcar') LIMIT 1;

-- 5. Galletas de Avena
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Galletas de Avena', 'Galletas caseras horneadas con avena integral y un toque de vainilla.', 5000, 25, '/images/galletas_avena.jpg', id_categoria
FROM categoria WHERE nombre = 'Galletas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Galletas de Avena') LIMIT 1;

-- 6. Torta de Matrimonio
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Torta de Matrimonio', 'Torta elegante de celebración con terminaciones finas de pastelería.', 35000, 5, '/images/torta_matrimonio.jpg', id_categoria
FROM categoria WHERE nombre = 'Tortas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Torta de Matrimonio') LIMIT 1;

-- 7. Macarons Surtidos
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Macarons Surtidos', 'Caja de macarons franceses artesanales de distintos sabores y colores.', 6500, 20, '/images/images/macarons_surtidos.jpg', id_categoria
FROM categoria WHERE nombre = 'Macarons'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Macarons Surtidos') LIMIT 1;

-- 8. Croissants Decorados
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Croissants Decorados', 'Croissants de mantequilla hojaldrados con glaseado y toppings artesanales.', 3500, 18, '/images/images/croissants_decorados.jpg', id_categoria
FROM categoria WHERE nombre = 'Croissants'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Croissants Decorados') LIMIT 1;

-- 9. Torta Red Velvet
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Torta Red Velvet', 'Bizcocho aterciopelado rojo con suave relleno y cubierta de queso crema.', 22000, 9, '/images/images/torta_red_velvet.jpg', id_categoria
FROM categoria WHERE nombre = 'Tortas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Torta Red Velvet') LIMIT 1;

-- 10. Tiramisú
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Tiramisú', 'Postre clásico italiano con bizcochos bañados en café, mascarpone y cacao.', 6500, 14, '/images/images/tiramisu.jpg', id_categoria
FROM categoria WHERE nombre = 'Postres'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Tiramisú') LIMIT 1;

-- 11. Galletas de Chocolate y Chips
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Galletas de Chocolate y Chips', 'Galletas crocantes por fuera y suaves por dentro con chips de chocolate.', 4500, 30, '/images/images/galletas_chocolate.jpg', id_categoria
FROM categoria WHERE nombre = 'Galletas'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Galletas de Chocolate y Chips') LIMIT 1;

-- 12. Cheesecake de Frutilla
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Cheesecake de Frutilla', 'Porción de cheesecake cremoso cubierto con salsa natural de frutillas.', 6500, 16, '/images/images/cheesecake_frutilla.jpg', id_categoria
FROM categoria WHERE nombre = 'Postres'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Cheesecake de Frutilla') LIMIT 1;

-- 13. Rollo de Canela
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Rollo de Canela', 'Rollo esponjoso horneado con canela aromática y glaseado dulce.', 3500, 22, '/images/images/rollos_canela.jpg', id_categoria
FROM categoria WHERE nombre = 'Croissants'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Rollo de Canela') LIMIT 1;

-- 14. Cupcakes de Chocolate
INSERT INTO producto (nombre, descripcion, precio, stock, imagen, id_categoria)
SELECT 'Cupcakes de Chocolate', 'Cupcake esponjoso de cacao decorado con crema batida artesanal.', 3000, 24, '/images/images/cupcakes_chocolate.jpg', id_categoria
FROM categoria WHERE nombre = 'Cupcakes'
AND NOT EXISTS (SELECT 1 FROM producto WHERE nombre = 'Cupcakes de Chocolate') LIMIT 1;

-- ==========================================
-- ACTUALIZAR LOS 3 PRODUCTOS DE PRUEBA ANTIGUOS
-- (Para que tomen las fotos y precios reales de productos.js)
-- ==========================================
UPDATE producto
SET imagen = '/images/imagestortachocolate.jpg',
    descripcion = 'Bizcocho húmedo de cacao con relleno y cobertura artesanal de chocolate.',
    precio = 15000
WHERE nombre = 'Torta de Chocolate';

UPDATE producto
SET imagen = '/images/galletas_avena.jpg',
    descripcion = 'Galletas caseras horneadas con avena integral y un toque de vainilla.',
    precio = 5000
WHERE nombre = 'Galletas de Avena';

UPDATE producto
SET imagen = '/images/brownie_chocolate.jpg',
    descripcion = 'Brownie artesanal intenso en cacao con centro húmedo.',
    precio = 12000
WHERE nombre = 'Brownie de Chocolate';

-- CONSULTAS DE COMPROBACION
SELECT * FROM categoria;
SELECT id_producto, nombre, precio, stock, imagen, id_categoria FROM producto;