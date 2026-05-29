/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.items.mapper;

/**
 *
 * @author GPG
 */

import com.ApiMifel.items.dto.ClasificacionResponse;
import com.ApiMifel.items.dto.ItemResponse;
import com.ApiMifel.items.entity.Clasificacion;
import com.ApiMifel.items.entity.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(target = "clasificaciones", source = "clasificaciones")
    ItemResponse toResponse(Item item);

    default ClasificacionResponse toClasificacionResponse(Clasificacion clasificacion) {
        if (clasificacion == null) {
            return null;
        }

        return ClasificacionResponse.builder()
                .categoria(clasificacion.getCategoria() != null ? clasificacion.getCategoria().getNombre() : null)
                .subcategoria(clasificacion.getSubcategoria() != null ? clasificacion.getSubcategoria().getNombre() : null)
                .genero(clasificacion.getGenero() != null ? clasificacion.getGenero().getNombre() : null)
                .etapa(clasificacion.getEtapa() != null ? clasificacion.getEtapa().getNombre() : null)
                .build();
    }
}
