/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.items.controller;

/**
 *
 * @author GPG
 */
import com.ApiMifel.items.dto.ItemRequest;
import com.ApiMifel.items.dto.ItemResponse;
import com.ApiMifel.items.service.ItemService;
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
    public ResponseEntity<List<ItemResponse>> search(@RequestBody(required = false) ItemRequest filter) {
        return ResponseEntity.ok(itemService.search(filter));
    }
}