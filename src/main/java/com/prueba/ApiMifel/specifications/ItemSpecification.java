/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.specifications;

/**
 *
 * @author GPG
 */

import com.prueba.ApiMifel.dto.ItemFilterRequest;
import com.prueba.ApiMifel.entity.Clasificacion;
import com.prueba.ApiMifel.entity.Item;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ItemSpecification {

    private ItemSpecification() {
    }

    public static Specification<Item> withFilters(ItemFilterRequest filter) {
        return (root, query, criteriaBuilder) -> {

            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            if (filter == null) {
                return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
            }

            if (filter.getIdItem() != null) {
                predicates.add(criteriaBuilder.equal(root.get("idItem"), filter.getIdItem()));
            }

            if (hasText(filter.getNombre())) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nombre")),
                        contains(filter.getNombre())
                ));
            }

            if (hasText(filter.getDescripcion())) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("descripcion")),
                        contains(filter.getDescripcion())
                ));
            }

            if (hasText(filter.getMarca())) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("marca")),
                        contains(filter.getMarca())
                ));
            }

            if (filter.getPrecioMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("precio"),
                        filter.getPrecioMin()
                ));
            }

            if (filter.getPrecioMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("precio"),
                        filter.getPrecioMax()
                ));
            }

            if (filter.getActivosMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("activos"),
                        filter.getActivosMin()
                ));
            }

            if (filter.getActivosMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("activos"),
                        filter.getActivosMax()
                ));
            }

            if (filter.getFechaRegistroDesde() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("fechaRegistro"),
                        filter.getFechaRegistroDesde()
                ));
            }

            if (filter.getFechaRegistroHasta() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("fechaRegistro"),
                        filter.getFechaRegistroHasta()
                ));
            }

            if (filter.getUltimoReciboDesde() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("ultimoRecibo"),
                        filter.getUltimoReciboDesde()
                ));
            }

            if (filter.getUltimoReciboHasta() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("ultimoRecibo"),
                        filter.getUltimoReciboHasta()
                ));
            }

            boolean hasClassificationFilter =
                    hasText(filter.getCategoria()) ||
                    hasText(filter.getSubcategoria()) ||
                    hasText(filter.getGenero()) ||
                    hasText(filter.getEtapa());

            if (hasClassificationFilter) {
                Join<Item, Clasificacion> clasificacionJoin =
                        root.join("clasificaciones", JoinType.INNER);

                if (hasText(filter.getCategoria())) {
                    predicates.add(criteriaBuilder.equal(
                            criteriaBuilder.lower(clasificacionJoin.get("categoria").get("nombre")),
                            normalize(filter.getCategoria())
                    ));
                }

                if (hasText(filter.getSubcategoria())) {
                    predicates.add(criteriaBuilder.equal(
                            criteriaBuilder.lower(clasificacionJoin.get("subcategoria").get("nombre")),
                            normalize(filter.getSubcategoria())
                    ));
                }

                if (hasText(filter.getGenero())) {
                    predicates.add(criteriaBuilder.equal(
                            criteriaBuilder.lower(clasificacionJoin.get("genero").get("nombre")),
                            normalize(filter.getGenero())
                    ));
                }

                if (hasText(filter.getEtapa())) {
                    predicates.add(criteriaBuilder.equal(
                            criteriaBuilder.lower(clasificacionJoin.get("etapa").get("nombre")),
                            normalize(filter.getEtapa())
                    ));
                }
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private static String contains(String value) {
        return "%" + normalize(value) + "%";
    }

    private static String normalize(String value) {
        return value.trim().toLowerCase();
    }
}