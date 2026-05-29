/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.items.repository;

/**
 *
 * @author GPG
 */

import com.ApiMifel.items.entity.Etapa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EtapaRepository extends JpaRepository<Etapa, Long> {

    Optional<Etapa> findByNombreIgnoreCase(String nombre);
}