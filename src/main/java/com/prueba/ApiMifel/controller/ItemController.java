/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.controller;

/**
 *
 * @author GPG
 */

import com.prueba.ApiMifel.dto.ItemFilterRequest;
import com.prueba.ApiMifel.dto.ItemResponse;
import com.prueba.ApiMifel.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/search")
    public ResponseEntity<List<ItemResponse>> search(@RequestBody(required = false) ItemFilterRequest filter) {
        return ResponseEntity.ok(itemService.search(filter));
    }
}