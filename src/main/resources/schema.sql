/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  GPG
 * Created: 29 may 2026
 */

DROP TABLE IF EXISTS clasificacion;
DROP TABLE IF EXISTS items;
DROP TABLE IF EXISTS subcategorias;
DROP TABLE IF EXISTS categorias;
DROP TABLE IF EXISTS genero;
DROP TABLE IF EXISTS etapa;

CREATE TABLE categorias(
    id_cat BIGINT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

CREATE TABLE subcategorias(
    id_sub_cat BIGINT PRIMARY KEY,
    id_cat BIGINT NOT NULL,
    nombre VARCHAR(50),

    CONSTRAINT fk_subcat_cat
    FOREIGN KEY(id_cat)
    REFERENCES categorias(id_cat)
);

CREATE TABLE genero(
    id_genero BIGINT PRIMARY KEY,
    nombre VARCHAR(20) UNIQUE
);

CREATE TABLE etapa(
    id_etapa BIGINT PRIMARY KEY,
    nombre VARCHAR(15) UNIQUE
);

CREATE TABLE items(
    id_item BIGINT PRIMARY KEY,

    nombre VARCHAR(100) NOT NULL,

    descripcion VARCHAR(256),

    marca VARCHAR(100) NOT NULL,

    precio DECIMAL(10,2) NOT NULL,

    activos INTEGER NOT NULL,

    fecha_registro DATE NOT NULL,

    ultimo_recibo DATE NOT NULL
);     

CREATE TABLE clasificacion(

    id_clasificacion BIGINT PRIMARY KEY,

    id_item BIGINT NOT NULL,

    id_cat BIGINT NOT NULL,

    id_sub_cat BIGINT,

    id_genero BIGINT,

    id_etapa BIGINT,

    CONSTRAINT fk_item
        FOREIGN KEY(id_item)
        REFERENCES items(id_item),

    CONSTRAINT fk_categoria
        FOREIGN KEY(id_cat)
        REFERENCES categorias(id_cat),

    CONSTRAINT fk_subcategoria
        FOREIGN KEY(id_sub_cat)
        REFERENCES subcategorias(id_sub_cat),

    CONSTRAINT fk_genero
        FOREIGN KEY(id_genero)
        REFERENCES genero(id_genero),

    CONSTRAINT fk_etapa
        FOREIGN KEY(id_etapa)
        REFERENCES etapa(id_etapa)
);