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
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;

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
            openMainView();
        } catch (SQLException e) {
            messageLabel.setText(e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            messageLabel.setText("No se pudo abrir la pantalla principal");
            e.printStackTrace();
        } catch (Exception e) {
            messageLabel.setText("Error inesperado al registrar");
            e.printStackTrace();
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
        URL mainViewUrl = MainApp.class.getResource("/fxml/main_view.fxml");

        if (mainViewUrl == null) {
            throw new IOException("No se encontró /fxml/main_view.fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(mainViewUrl);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load(), 520, 380);

        stage.setTitle("New Generation MFL");
        stage.setScene(scene);
    }
}