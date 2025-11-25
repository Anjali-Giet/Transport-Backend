package com.transport.Tranpost.util;

import com.google.gson.Gson;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class EncryptionUtil {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public String base64Decode(String value) {
        return new String(Base64.getDecoder().decode(value));
    }

    public String base64Encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes());
    }

    public String hashPassword(String plainPassword) {
        return encoder.encode(plainPassword);
    }

    public boolean checkPassword(String plainPassword, String hashedPassword) {
        return encoder.matches(plainPassword, hashedPassword);
    }

    // Deserialize JSON from base64 encoded string
    public <T> T decryptToObject(String encryptedData, Class<T> clazz) {
        String json = base64Decode(encryptedData);
        return new Gson().fromJson(json, clazz);
    }
}
