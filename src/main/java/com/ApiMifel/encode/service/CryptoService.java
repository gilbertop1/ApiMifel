/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiMifel.encode.service;

/**
 *
 * @author GPG
 */
import com.ApiMifel.common.exceptions.Exceptions;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class CryptoService {

    @Value("${crypto.aes-key}")
    private String aesKey;

    @Value("${crypto.aes-iv}")
    private String aesIv;

    public String encrypt(String texto) {
        try {
            validateKeyAndIv();

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

            SecretKeySpec keySpec = new SecretKeySpec(
                    aesKey.getBytes(StandardCharsets.UTF_8),
                    "AES"
            );

            IvParameterSpec ivSpec = new IvParameterSpec(
                    aesIv.getBytes(StandardCharsets.UTF_8)
            );

            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

            byte[] encryptedBytes = cipher.doFinal(
                    texto.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(encryptedBytes);

        } catch (Exception ex) {
            throw new Exceptions("Error al cifrar la información", ex);
        }
    }

    private void validateKeyAndIv() {
        int keyLength = aesKey.getBytes(StandardCharsets.UTF_8).length;
        int ivLength = aesIv.getBytes(StandardCharsets.UTF_8).length;

        if (keyLength != 16 && keyLength != 24 && keyLength != 32) {
            throw new Exceptions("La llave AES debe tener 16, 24 o 32 bytes");
        }

        if (ivLength != 16) {
            throw new Exceptions("El vector de inicialización debe tener 16 bytes");
        }
    }
}