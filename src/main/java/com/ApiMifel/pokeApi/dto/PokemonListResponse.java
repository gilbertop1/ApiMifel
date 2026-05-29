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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonListResponse {

    private Integer count;
    private String next;
    private String previous;
    private List<PokemonBasicResponse> results;
}