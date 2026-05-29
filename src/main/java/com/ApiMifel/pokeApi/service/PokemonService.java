/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.pokeApi.service;

/**
 *
 * @author GPG
 */

import com.ApiMifel.pokeApi.client.PokemonClient;
import com.ApiMifel.pokeApi.dto.PokemonBasicResponse;
import com.ApiMifel.pokeApi.dto.PokemonListResponse;
import com.ApiMifel.pokeApi.dto.PokemonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonClient pokemonClient;

    public PokemonResponse getDitto() {
        return getPokemonByName("ditto");
    }

    public PokemonResponse getPokemonByName(String name) {
        Map<String, Object> response = pokemonClient.getPokemonByName(name);

        return PokemonResponse.builder()
                .id((Integer) response.get("id"))
                .name((String) response.get("name"))
                .height((Integer) response.get("height"))
                .weight((Integer) response.get("weight"))
                .baseExperience((Integer) response.get("base_experience"))
                .abilities(extractAbilities(response))
                .types(extractTypes(response))
                .moves(extractMoves(response))
                .stats(extractStats(response))
                .sprite(extractSprite(response))
                .build();
    }
    
    public Map<String, Object> getDittoRaw() {
        return pokemonClient.getPokemonByName("ditto");
    }

    public PokemonListResponse getPokemonList(Integer limit, Integer offset) {
        Map<String, Object> response = pokemonClient.getPokemonList(limit, offset);

        List<Map<String, Object>> results =
                (List<Map<String, Object>>) response.get("results");

        List<PokemonBasicResponse> pokemon =
                results.stream()
                        .map(item -> PokemonBasicResponse.builder()
                                .name((String) item.get("name"))
                                .url((String) item.get("url"))
                                .build())
                        .toList();

        return PokemonListResponse.builder()
                .count((Integer) response.get("count"))
                .next((String) response.get("next"))
                .previous((String) response.get("previous"))
                .results(pokemon)
                .build();
    }

    private List<String> extractAbilities(Map<String, Object> response) {
        List<Map<String, Object>> abilities =
                (List<Map<String, Object>>) response.get("abilities");

        return abilities.stream()
                .map(item -> (Map<String, Object>) item.get("ability"))
                .map(ability -> (String) ability.get("name"))
                .toList();
    }

    private List<String> extractTypes(Map<String, Object> response) {
        List<Map<String, Object>> types =
                (List<Map<String, Object>>) response.get("types");

        return types.stream()
                .map(item -> (Map<String, Object>) item.get("type"))
                .map(type -> (String) type.get("name"))
                .toList();
    }

    private List<String> extractMoves(Map<String, Object> response) {
        List<Map<String, Object>> moves =
                (List<Map<String, Object>>) response.get("moves");

        return moves.stream()
                .map(item -> (Map<String, Object>) item.get("move"))
                .map(move -> (String) move.get("name"))
                .toList();
    }

    private Map<String, Integer> extractStats(Map<String, Object> response) {
        List<Map<String, Object>> stats =
                (List<Map<String, Object>>) response.get("stats");

        return stats.stream()
                .collect(java.util.stream.Collectors.toMap(
                        item -> {
                            Map<String, Object> stat =
                                    (Map<String, Object>) item.get("stat");

                            return (String) stat.get("name");
                        },
                        item -> (Integer) item.get("base_stat")
                ));
    }

    private String extractSprite(Map<String, Object> response) {
        Map<String, Object> sprites =
                (Map<String, Object>) response.get("sprites");

        return (String) sprites.get("front_default");
    }
}