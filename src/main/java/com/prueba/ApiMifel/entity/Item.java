/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.entity;

/**
 *
 * @author GPG
 */

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @Column(name = "id_item")
    private Long idItem;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", length = 256)
    private String descripcion;

    @Column(name = "marca", nullable = false, length = 100)
    private String marca;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "activos", nullable = false)
    private Integer activos;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @Column(name = "ultimo_recibo", nullable = false)
    private LocalDate ultimoRecibo;

    @OneToMany(mappedBy = "item", fetch = FetchType.LAZY)
    private List<Clasificacion> clasificaciones = new ArrayList<>();
}