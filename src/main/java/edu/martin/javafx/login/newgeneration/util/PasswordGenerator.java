package edu.martin.javafx.login.newgeneration.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordGenerator {

    public static void main(String[] args) {
        String password = "admin123";
        String hash = hashPassword(password);

        System.out.println("Password: " + password);
        System.out.println("Hash para BD: " + hash);
        System.out.println("UPDATE usuarios SET password_hash = '" + hash + "', rol = 'ADMIN' WHERE username = 'admin';");
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al hashear la contraseña", e);
        }
    }
}