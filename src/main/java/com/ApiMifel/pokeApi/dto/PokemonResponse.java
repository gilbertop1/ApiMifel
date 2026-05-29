/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.pokeApi.dto;

/**
 *
 * @author GPG
 */

import lombok.*;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonResponse {

    private Integer id;
    private String name;
    private Integer height;
    private Integer weight;
    private Integer baseExperience;
    private List<String> abilities;
    private List<String> types;
    private List<String> moves;
    private Map<String, Integer> stats;
    private String sprite;
}