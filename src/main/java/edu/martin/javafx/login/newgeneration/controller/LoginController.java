package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.model.Rol;
import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.service.UsuarioService;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Optional;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final UsuarioService usuarioService = new UsuarioService();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            messageLabel.setText("Cubre usuario y contraseña");
            return;
        }

        try {
            Optional<Usuario> usuario = usuarioService.login(username, password);

            if (usuario.isPresent()) {
                AppShell.getInstance().setCurrentUser(usuario.get());

                if (usuario.get().getRol() == Rol.ADMIN) {
                    AppShell.getInstance().loadView(View.ADMIN_USERS);
                } else {
                    AppShell.getInstance().loadView(View.MAIN);
                }
            } else {
                messageLabel.setText("Usuario o contraseña incorrectos");
            }

        } catch (Exception e) {
            messageLabel.setText("Error al iniciar sesión");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegister() {
        AppShell.getInstance().loadView(View.REGISTER);
    }
}