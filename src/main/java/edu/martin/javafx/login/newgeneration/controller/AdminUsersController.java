package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.dao.UsuarioDAO;
import edu.martin.javafx.login.newgeneration.model.Rol;
import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class AdminUsersController {

    @FXML private TableView<Usuario> usersTable;
    @FXML private TableColumn<Usuario, Integer> idColumn;
    @FXML private TableColumn<Usuario, String> usernameColumn;
    @FXML private TableColumn<Usuario, String> emailColumn;
    @FXML private TableColumn<Usuario, String> passwordColumn;
    @FXML private TableColumn<Usuario, LocalDate> birthDateColumn;
    @FXML private TableColumn<Usuario, Integer> pointsColumn;
    @FXML private TableColumn<Usuario, Rol> rolColumn;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("idUsuario"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("passwordHash"));
        birthDateColumn.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("puntos"));
        rolColumn.setCellValueFactory(new PropertyValueFactory<>("rol"));

        usersTable.setItems(FXCollections.observableArrayList(usuarioDAO.findAll()));
    }

    @FXML
    private void handleDownloadTxt() {
        List<Usuario> usuarios = usuarioDAO.findAll();

        try (FileWriter writer = new FileWriter("usuarios_admin.txt")) {
            for (Usuario usuario : usuarios) {
                writer.write("ID: " + usuario.getIdUsuario() + "\n");
                writer.write("Username: " + usuario.getUsername() + "\n");
                writer.write("Email: " + usuario.getEmail() + "\n");
                writer.write("Password Hash UTF-8: " + usuario.getPasswordHash() + "\n");
                writer.write("Fecha nacimiento: " + usuario.getFechaNacimiento() + "\n");
                writer.write("Puntos: " + usuario.getPuntos() + "\n");
                writer.write("Rol: " + usuario.getRol() + "\n");
                writer.write("-----------------------------\n");
            }

            showAlert("TXT descargado", "Archivo creado: usuarios_admin.txt");

        } catch (IOException e) {
            showAlert("Error", "No se pudo crear el archivo TXT");
        }
    }

    @FXML
    private void handleBackToLogin() {
        AppShell.getInstance().setCurrentUser(null);
        AppShell.getInstance().loadView(View.LOGIN);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}