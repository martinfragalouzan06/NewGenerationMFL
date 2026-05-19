package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.MainApp;
import edu.martin.javafx.login.newgeneration.service.UsuarioService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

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
    private void handleRegister() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();
        LocalDate birthDate = birthDatePicker.getValue();

        if (username.isBlank() || password.isBlank() || email.isBlank() || birthDate == null) {
            messageLabel.setText("Cubre todos los campos");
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
            openMainView();
        } catch (SQLException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void handleBackToLogin() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApp.class.getResource("/fxml/login_view.fxml")
        );

        Stage stage = (Stage) usernameField.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load(), 420, 320);

        stage.setTitle("New Generation MFL");
        stage.setScene(scene);
    }

    private void openMainView() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApp.class.getResource("/fxml/main_view.fxml")
        );

        Stage stage = (Stage) usernameField.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load(), 520, 380);

        stage.setTitle("New Generation MFL");
        stage.setScene(scene);
    }
}