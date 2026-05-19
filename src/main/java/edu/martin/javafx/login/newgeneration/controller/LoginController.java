package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.MainApp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            messageLabel.setText("Cubre el usuario y la contraseña");
            return;
        }

        // Temporal hasta conectar con MySQL y UsuarioService.
        if (username.equals("admin") && password.equals("admin")) {
            openMainView();
        } else {
            messageLabel.setText("Usuario o contraseña incorrectos");
        }
    }

    @FXML
    private void handleRegister() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApp.class.getResource("/fxml/register_view.fxml")
        );

        Stage stage = (Stage) usernameField.getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load(), 420, 420);

        stage.setTitle("Registro - New Generation MFL");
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