package edu.martin.javafx.login.newgeneration.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            messageLabel.setText("Cubre el usuario y la contraseña");
            return;
        }

        // Temporal hasta conectar con MySQL y UsuarioService.
        if (username.equals("admin") && password.equals("admin")) {
            messageLabel.setText("Login correcto");
        } else {
            messageLabel.setText("Usuario o contraseña incorrectos");
        }
    }

    @FXML
    private void handleRegister() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Registro");
        alert.setHeaderText("Registro de usuario");
        alert.setContentText("Más adelante abriremos aquí la pantalla de registro.");
        alert.showAndWait();
    }
}