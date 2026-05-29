/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.config;

/**
 *
 * @author GPG
 */
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestPokeApiConfig {

    @Value("${pokeapi.base-url}")
    private String baseUrl;

    @Bean
    public RestClient pokeApiRestClient() {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }
}