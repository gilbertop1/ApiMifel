/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prueba.ApiMifel.repository;

/**
 *
 * @author GPG
 */
import com.prueba.ApiMifel.entity.Subcategoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubcategoriaRepository extends JpaRepository<Subcategoria, Long> {

    Optional<Subcategoria> findByNombreIgnoreCase(String nombre);

    List<Subcategoria> findByCategoriaNombreIgnoreCase(String nombreCategoria);
}