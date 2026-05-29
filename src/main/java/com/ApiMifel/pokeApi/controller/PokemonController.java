/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.pokeApi.controller;

/**
 *
 * @author GPG
 */

import com.ApiMifel.pokeApi.dto.PokemonListResponse;
import com.ApiMifel.pokeApi.dto.PokemonResponse;
import com.ApiMifel.pokeApi.service.PokemonService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
public class PokemonController {

    private final PokemonService pokemonService;

    @GetMapping("/ditto/raw") //requerimiento solicitado explicitamente
        public ResponseEntity<Map<String, Object>> getDittoRaw() {
            return ResponseEntity.ok(pokemonService.getDittoRaw());
    }

    @GetMapping("/{name}")
    public ResponseEntity<PokemonResponse> getPokemonByName(
            @PathVariable String name
    ) {
        return ResponseEntity.ok(pokemonService.getPokemonByName(name));
    }

    @GetMapping
    public ResponseEntity<PokemonListResponse> getPokemonList(
            @RequestParam(defaultValue = "20") Integer limit,
            @RequestParam(defaultValue = "0") Integer offset
    ) {
        return ResponseEntity.ok(pokemonService.getPokemonList(limit, offset));
    }
}