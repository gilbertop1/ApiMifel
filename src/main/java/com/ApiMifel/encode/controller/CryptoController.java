/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.encode.controller;

/**
 *
 * @author GPG
 */

import com.ApiMifel.encode.dto.EncryptRequest;
import com.ApiMifel.encode.dto.EncryptResponse;
import com.ApiMifel.encode.service.CryptoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/crypto")
@RequiredArgsConstructor
public class CryptoController {

    private final CryptoService cryptoService;

    @PostMapping("/encrypt")
    public ResponseEntity<EncryptResponse> encrypt(
            @Valid @RequestBody EncryptRequest request
    ) {
        String encryptedText = cryptoService.encrypt(request.getTexto());

        return ResponseEntity.ok(
                EncryptResponse.builder()
                        .textoOriginal(request.getTexto())
                        .textoCifrado(encryptedText)
                        .build()
        );
    }
}