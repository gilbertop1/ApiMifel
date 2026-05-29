/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.services;

/**
 *
 * @author GPG
 */

import com.prueba.ApiMifel.dto.ItemFilterRequest;
import com.prueba.ApiMifel.dto.ItemResponse;
import com.prueba.ApiMifel.entity.Item;
import com.prueba.ApiMifel.mapper.ItemMapper;
import com.prueba.ApiMifel.repository.ItemRepository;
import com.prueba.ApiMifel.specifications.ItemSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<ItemResponse> search(ItemFilterRequest filter) {
        List<Item> items = itemRepository.findAll(ItemSpecification.withFilters(filter));

        return items.stream()
                .map(itemMapper::toResponse)
                .toList();
    }
}