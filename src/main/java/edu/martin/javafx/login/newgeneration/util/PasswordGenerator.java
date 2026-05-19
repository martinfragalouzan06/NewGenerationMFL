package edu.martin.javafx.login.newgeneration.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Utilidad auxiliar para generar hashes de contraseñas manualmente.
 * Útil para insertar usuarios iniciales en la base de datos.
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        String password = "admin123";
        String hash = hashPassword(password);

        System.out.println("Password: " + password);
        System.out.println("Hash para BD: " + hash);

        // Generar SQL de ejemplo para New Generation MFL
        System.out.println("\nSQL para insertar usuario admin:");
        System.out.println("""
                INSERT INTO usuarios (username, password_hash, email, fecha_nacimiento, puntos)
                VALUES ('admin', '%s', 'admin@newgeneration.com', '2000-01-01', 0);
                """.formatted(hash));

        System.out.println("SQL para actualizar usuario admin:");
        System.out.println("UPDATE usuarios SET password_hash = '" + hash + "' WHERE username = 'admin';");
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] hash = messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al hashear la contraseña", e);
        }
    }

    /*
        Para el login:
        ususario: admin
        password: admin123
    */
}