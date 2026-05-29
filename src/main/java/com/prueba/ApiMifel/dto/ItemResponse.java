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
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemResponse {

    private Long idItem;

    private String nombre;

    private String descripcion;

    private String marca;

    private BigDecimal precio;

    private Integer activos;

    private LocalDate fechaRegistro;

    private LocalDate ultimoRecibo;

    private List<ClasificacionResponse> clasificaciones;
}
