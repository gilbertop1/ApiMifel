/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.dto;

/**
 *
 * @author GPG
 */

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemFilterRequest {

    private Long idItem;

    private String nombre;

    private String descripcion;

    private String marca;

    private BigDecimal precioMin;

    private BigDecimal precioMax;

    private Integer activosMin;

    private Integer activosMax;

    private LocalDate fechaRegistroDesde;

    private LocalDate fechaRegistroHasta;

    private LocalDate ultimoReciboDesde;

    private LocalDate ultimoReciboHasta;

    private String categoria;

    private String subcategoria;

    private String genero;

    private String etapa;
}
