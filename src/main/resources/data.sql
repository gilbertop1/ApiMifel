/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  GPG
 * Created: 29 may 2026
 */

INSERT INTO categorias(id_cat, nombre) VALUES (1,'HOGAR');
INSERT INTO categorias(id_cat, nombre) VALUES (2,'JUGUETERIA');
INSERT INTO categorias(id_cat, nombre) VALUES (3,'TECNOLOGIA');
INSERT INTO categorias(id_cat, nombre) VALUES (4,'MODA');
INSERT INTO categorias(id_cat, nombre) VALUES (5,'ALIMENTOS');
INSERT INTO categorias(id_cat, nombre) VALUES (6,'BELLEZA');
INSERT INTO categorias(id_cat, nombre) VALUES (7,'PAPELERIA');
INSERT INTO categorias(id_cat, nombre) VALUES (8,'AUTOMOVIL');
INSERT INTO categorias(id_cat, nombre) VALUES (9,'MASCOTAS');

-- HOGAR
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (1, 1, 'COCINA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (2, 1, 'LIMPIEZA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (3, 1, 'BANO');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (4, 1, 'HERRAMIENTAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (5, 1, 'JARDINERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (6, 1, 'MUEBLERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (7, 1, 'ELECTRODOMESTICOS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (8, 1, 'DECORACION');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (9, 1, 'OTROS');

-- TECNOLOGIA
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (10, 3, 'CONSOLAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (11, 3, 'CELULARES');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (12, 3, 'PANTALLAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (13, 3, 'COMPUTADORAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (14, 3, 'ENTRETENIMIENTO');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (15, 3, 'SONIDO');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (16, 3, 'OTROS');

-- MODA
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (17, 4, 'PANTALONES');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (18, 4, 'PLAYERAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (19, 4, 'SUETERES');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (20, 4, 'CALZADO');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (21, 4, 'ACCESORIOS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (22, 4, 'OTROS');

-- ALIMENTOS
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (23, 5, 'PANADERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (24, 5, 'CARNICERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (25, 5, 'MARISCOS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (26, 5, 'SALSAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (27, 5, 'LACTEOS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (28, 5, 'FRUTAS_Y_VERDURAS');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (29, 5, 'REPOSTERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (30, 5, 'DULCERIA');
INSERT INTO subcategorias(id_sub_cat, id_cat, nombre) VALUES (31, 5, 'OTROS');

INSERT INTO genero VALUES (1,'HOMBRE');
INSERT INTO genero VALUES (2,'MUJER');
INSERT INTO genero VALUES (3,'UNISEX');

INSERT INTO etapa VALUES (1,'NINO');
INSERT INTO etapa VALUES (2,'JOVEN');
INSERT INTO etapa VALUES (3,'ADULTO');

-- =========================
-- ITEMS
-- =========================

INSERT INTO items VALUES (1, 'Sarten Antiadherente', 'Sarten de aluminio con recubrimiento antiadherente', 'T-Fal', 349.90, 25, '2026-01-10', '2026-05-15');
INSERT INTO items VALUES (2, 'Juego de Cuchillos', 'Set de 6 cuchillos de acero inoxidable', 'Tramontina', 499.00, 18, '2026-01-12', '2026-05-10');
INSERT INTO items VALUES (3, 'Detergente Liquido', 'Detergente liquido multiusos de 3 litros', 'Ariel', 189.50, 60, '2026-01-15', '2026-05-20');
INSERT INTO items VALUES (4, 'Escoba Profesional', 'Escoba de uso domestico con mango reforzado', 'Vileda', 95.00, 40, '2026-01-20', '2026-05-18');
INSERT INTO items VALUES (5, 'Taladro Electrico', 'Taladro electrico de 500W para uso domestico', 'Bosch', 1299.00, 10, '2026-02-01', '2026-05-11');
INSERT INTO items VALUES (6, 'Mesa Plegable', 'Mesa plegable rectangular para interiores y exteriores', 'Lifetime', 899.00, 15, '2026-02-03', '2026-05-12');

INSERT INTO items VALUES (7, 'Nintendo Switch', 'Consola Nintendo Switch color neon', 'Nintendo', 6499.00, 8, '2026-02-05', '2026-05-09');
INSERT INTO items VALUES (8, 'iPhone 15', 'Smartphone Apple iPhone 15 de 128GB', 'Apple', 16999.00, 6, '2026-02-07', '2026-05-08');
INSERT INTO items VALUES (9, 'Smart TV 55', 'Pantalla Smart TV 55 pulgadas 4K UHD', 'LG', 9999.00, 12, '2026-02-10', '2026-05-13');
INSERT INTO items VALUES (10, 'Laptop Ideapad', 'Laptop Lenovo Ideapad Ryzen 5 con 16GB RAM', 'Lenovo', 13999.00, 7, '2026-02-12', '2026-05-14');
INSERT INTO items VALUES (11, 'Barra de Sonido', 'Barra de sonido Bluetooth con subwoofer', 'Sony', 3499.00, 14, '2026-02-15', '2026-05-16');
INSERT INTO items VALUES (12, 'Audifonos Bluetooth', 'Audifonos inalambricos con cancelacion de ruido', 'JBL', 1599.00, 30, '2026-02-18', '2026-05-17');

INSERT INTO items VALUES (13, 'Pantalon Hombre Adulto', 'Pantalon de mezclilla corte regular para hombre adulto', 'Levis', 899.00, 22, '2026-03-01', '2026-05-05');
INSERT INTO items VALUES (14, 'Pantalon Mujer Adulto', 'Pantalon de mezclilla corte skinny para mujer adulta', 'Zara', 799.00, 20, '2026-03-02', '2026-05-06');
INSERT INTO items VALUES (15, 'Playera Nino', 'Playera de algodon para nino', 'Optima', 149.00, 35, '2026-03-03', '2026-05-07');
INSERT INTO items VALUES (16, 'Playera Nina', 'Playera de algodon para nina', 'Optima', 149.00, 33, '2026-03-04', '2026-05-07');
INSERT INTO items VALUES (17, 'Tenis Juveniles', 'Tenis deportivos unisex para joven', 'Nike', 1299.00, 17, '2026-03-05', '2026-05-08');
INSERT INTO items VALUES (18, 'Bolso Mujer', 'Bolso casual para mujer adulta', 'Cloe', 1199.00, 9, '2026-03-06', '2026-05-09');

INSERT INTO items VALUES (19, 'Pan Integral', 'Pan integral de caja 680g', 'Bimbo', 59.90, 80, '2026-03-10', '2026-05-22');
INSERT INTO items VALUES (20, 'Leche Deslactosada', 'Leche deslactosada 1 litro', 'Lala', 32.50, 100, '2026-03-11', '2026-05-23');
INSERT INTO items VALUES (21, 'Queso Oaxaca', 'Queso Oaxaca fresco por pieza', 'NocheBuena', 96.00, 45, '2026-03-12', '2026-05-21');
INSERT INTO items VALUES (22, 'Manzana Roja', 'Manzana roja por kilogramo', 'Campo Vivo', 48.90, 70, '2026-03-13', '2026-05-24');
INSERT INTO items VALUES (23, 'Salsa Verde', 'Salsa verde en frasco 500g', 'Herdez', 27.50, 90, '2026-03-14', '2026-05-22');
INSERT INTO items VALUES (24, 'Pastel de Chocolate', 'Pastel de chocolate familiar', 'El Globo', 299.00, 12, '2026-03-15', '2026-05-20');

INSERT INTO items VALUES (25, 'Perfume Hombre', 'Perfume masculino de 100ml', 'Nautica', 699.00, 16, '2026-04-01', '2026-05-15');
INSERT INTO items VALUES (26, 'Perfume Mujer', 'Perfume femenino de 100ml', 'Guess', 849.00, 14, '2026-04-02', '2026-05-15');

INSERT INTO items VALUES (27, 'Tijeras Escolares', 'Tijeras escolares punta roma', 'Barrilito', 39.90, 120, '2026-04-05', '2026-05-18');
INSERT INTO items VALUES (28, 'Paquete 500 Hojas', 'Paquete de 500 hojas blancas tamano carta', 'Scribe', 129.00, 75, '2026-04-06', '2026-05-18');

INSERT INTO items VALUES (29, 'Aceite Motor', 'Aceite sintetico para motor 5W-30', 'Mobil', 249.00, 28, '2026-04-10', '2026-05-19');
INSERT INTO items VALUES (30, 'Croquetas Premium', 'Croquetas premium para perro adulto 5kg', 'Pedigree', 399.00, 34, '2026-04-12', '2026-05-19');

-- =========================
-- CLASIFICACION
-- =========================

-- HOGAR
INSERT INTO clasificacion VALUES (1, 1, 1, 1, NULL, NULL);
INSERT INTO clasificacion VALUES (2, 2, 1, 1, NULL, NULL);
INSERT INTO clasificacion VALUES (3, 3, 1, 2, NULL, NULL);
INSERT INTO clasificacion VALUES (4, 4, 1, 2, NULL, NULL);
INSERT INTO clasificacion VALUES (5, 5, 1, 4, NULL, NULL);
INSERT INTO clasificacion VALUES (6, 6, 1, 6, NULL, NULL);

-- TECNOLOGIA
INSERT INTO clasificacion VALUES (7, 7, 3, 10, 3, 2);
INSERT INTO clasificacion VALUES (8, 8, 3, 11, 3, 3);
INSERT INTO clasificacion VALUES (9, 9, 3, 12, 3, 3);
INSERT INTO clasificacion VALUES (10, 10, 3, 13, 3, 3);
INSERT INTO clasificacion VALUES (11, 11, 3, 15, 3, 3);
INSERT INTO clasificacion VALUES (12, 12, 3, 15, 3, 2);

-- MODA
INSERT INTO clasificacion VALUES (13, 13, 4, 17, 1, 3);
INSERT INTO clasificacion VALUES (14, 14, 4, 17, 2, 3);
INSERT INTO clasificacion VALUES (15, 15, 4, 18, 1, 1);
INSERT INTO clasificacion VALUES (16, 16, 4, 18, 2, 1);
INSERT INTO clasificacion VALUES (17, 17, 4, 20, 3, 2);
INSERT INTO clasificacion VALUES (18, 18, 4, 21, 2, 3);

-- ALIMENTOS
INSERT INTO clasificacion VALUES (19, 19, 5, 23, NULL, NULL);
INSERT INTO clasificacion VALUES (20, 20, 5, 27, NULL, NULL);
INSERT INTO clasificacion VALUES (21, 21, 5, 27, NULL, NULL);
INSERT INTO clasificacion VALUES (22, 22, 5, 28, NULL, NULL);
INSERT INTO clasificacion VALUES (23, 23, 5, 26, NULL, NULL);
INSERT INTO clasificacion VALUES (24, 24, 5, 29, NULL, NULL);

-- BELLEZA
INSERT INTO clasificacion VALUES (25, 25, 6, NULL, 1, 3);
INSERT INTO clasificacion VALUES (26, 26, 6, NULL, 2, 3);

-- PAPELERIA
INSERT INTO clasificacion VALUES (27, 27, 7, NULL, NULL, NULL);
INSERT INTO clasificacion VALUES (28, 28, 7, NULL, NULL, NULL);

-- AUTOMOVIL
INSERT INTO clasificacion VALUES (29, 29, 8, NULL, NULL, NULL);

-- MASCOTAS
INSERT INTO clasificacion VALUES (30, 30, 9, NULL, NULL, NULL);