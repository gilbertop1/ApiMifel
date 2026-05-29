/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.items.service;

/**
 *
 * @author GPG
 */
import com.ApiMifel.items.dto.ItemRequest;
import com.ApiMifel.items.dto.ItemResponse;
import com.ApiMifel.items.entity.Item;
import com.ApiMifel.items.mapper.ItemMapper;
import com.ApiMifel.items.repository.ItemRepository;
import com.ApiMifel.items.specification.ItemSpecification;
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
    public List<ItemResponse> search(ItemRequest filter) {
        List<Item> items = itemRepository.findAll(ItemSpecification.withFilters(filter));

        return items.stream()
                .map(itemMapper::toResponse)
                .toList();
    }
}