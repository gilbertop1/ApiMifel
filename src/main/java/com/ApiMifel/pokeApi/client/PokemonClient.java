/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.pokeApi.client;

/**
 *
 * @author GPG
 */

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PokemonClient {

    private final RestClient pokeApiRestClient;
    
    public Map<String, Object> getPokemonRawByName(String name) {
    return pokeApiRestClient.get()
            .uri("/pokemon/{name}", name.toLowerCase())
            .retrieve()
            .body(Map.class);
    }

    public Map<String, Object> getPokemonByName(String name) {
        return pokeApiRestClient.get()
                .uri("/pokemon/{name}", name.toLowerCase())
                .retrieve()
                .body(Map.class);
    }

    public Map<String, Object> getPokemonList(Integer limit, Integer offset) {
        return pokeApiRestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/pokemon")
                        .queryParam("limit", limit)
                        .queryParam("offset", offset)
                        .build())
                .retrieve()
                .body(Map.class);
    }
}