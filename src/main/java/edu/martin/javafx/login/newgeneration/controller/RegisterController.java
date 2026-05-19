package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.service.UsuarioService;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

public class RegisterController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField emailField;

    @FXML
    private DatePicker birthDatePicker;

    @FXML
    private Label messageLabel;

    private final UsuarioService usuarioService = new UsuarioService();

    @FXML
    private void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();
        LocalDate birthDate = birthDatePicker.getValue();

        if (username.isBlank() || password.isBlank() || email.isBlank() || birthDate == null) {
            messageLabel.setText("Cubre todos los campos");
            return;
        }

        if (birthDate.isAfter(LocalDate.now()) || birthDate.isEqual(LocalDate.now())) {
            messageLabel.setText("La fecha de nacimiento no puede ser hoy ni una fecha futura");
            return;
        }

        int edad = Period.between(birthDate, LocalDate.now()).getYears();

        if (edad <= 18 || edad > 90) {
            messageLabel.setText("La edad debe ser mayor de 18 y menor o igual a 90 años");
            return;
        }

        if (!email.contains("@")) {
            messageLabel.setText("Introduce un email válido");
            return;
        }

        if (password.length() < 4) {
            messageLabel.setText("La contraseña debe tener al menos 4 caracteres");
            return;
        }

        try {
            usuarioService.registrarUsuario(username, password, email, birthDate);

            Optional<Usuario> usuario = usuarioService.login(username, password);
            usuario.ifPresent(value -> AppShell.getInstance().setCurrentUser(value));

            AppShell.getInstance().loadView(View.MAIN);

        } catch (SQLException e) {
            messageLabel.setText(e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            messageLabel.setText("Error inesperado al registrar");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackToLogin() {
        AppShell.getInstance().loadView(View.LOGIN);
    }
}