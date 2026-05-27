package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.dao.UsuarioDAO;
import edu.martin.javafx.login.newgeneration.model.Rol;
import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.FileChooser;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LocalDateStringConverter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class AdminUsersController {

    @FXML private Label adminSessionLabel;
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
        Usuario admin = AppShell.getInstance().getCurrentUser();
        usersTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        if (admin != null) {
            adminSessionLabel.setText("Has iniciado sesión como admin: " + admin.getUsername());
        }

        usersTable.setEditable(true);

        idColumn.setCellValueFactory(new PropertyValueFactory<>("idUsuario"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("passwordHash"));
        birthDateColumn.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("puntos"));
        rolColumn.setCellValueFactory(new PropertyValueFactory<>("rol"));

        usernameColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        emailColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        passwordColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        birthDateColumn.setCellFactory(TextFieldTableCell.forTableColumn(new LocalDateStringConverter()));
        pointsColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));

        usernameColumn.setOnEditCommit(e -> e.getRowValue().setUsername(e.getNewValue()));
        emailColumn.setOnEditCommit(e -> e.getRowValue().setEmail(e.getNewValue()));
        passwordColumn.setOnEditCommit(e -> e.getRowValue().setPasswordHash(e.getNewValue()));
        birthDateColumn.setOnEditCommit(e -> e.getRowValue().setFechaNacimiento(e.getNewValue()));
        pointsColumn.setOnEditCommit(e -> e.getRowValue().setPuntos(e.getNewValue()));

        cargarUsuarios();
    }

    private void cargarUsuarios() {
        usersTable.setItems(FXCollections.observableArrayList(usuarioDAO.findAllAdminView()));
    }

    @FXML
    private void handleSaveChanges() {
        Usuario usuario = usersTable.getSelectionModel().getSelectedItem();

        if (usuario == null) {
            showAlert("Aviso", "Selecciona un usuario");
            return;
        }

        try {
            usuarioDAO.update(usuario);
            cargarUsuarios();
            showAlert("Guardado", "Usuario actualizado correctamente");

        } catch (SQLException e) {
            showAlert("Error", "No se pudo actualizar el usuario");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteUser() {
        Usuario usuario = usersTable.getSelectionModel().getSelectedItem();

        if (usuario == null) {
            showAlert("Aviso", "Selecciona un usuario");
            return;
        }

        try {
            usuarioDAO.delete(usuario.getIdUsuario());
            cargarUsuarios();
            showAlert("Eliminado", "Usuario eliminado correctamente");

        } catch (SQLException e) {
            showAlert("Error", "No se pudo eliminar el usuario");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDownloadTxt() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar usuarios");
        fileChooser.setInitialFileName("usuarios_admin.txt");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("TXT", "*.txt"));

        File file = fileChooser.showSaveDialog(AppShell.getInstance().getPrimaryStage());

        if (file == null) {
            return;
        }

        List<Usuario> usuarios = usuarioDAO.findAllAdminView();

        try (FileWriter writer = new FileWriter(file)) {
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

            showAlert("TXT descargado", "Archivo creado correctamente");

        } catch (IOException e) {
            showAlert("Error", "No se pudo crear el TXT");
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