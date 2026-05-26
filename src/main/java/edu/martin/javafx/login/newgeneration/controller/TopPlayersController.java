package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.dao.UsuarioDAO;
import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TopPlayersController {

    @FXML private TableView<Usuario> playersTable;
    @FXML private TableColumn<Usuario, String> usernameColumn;
    @FXML private TableColumn<Usuario, Integer> pointsColumn;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void initialize() {
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("puntos"));

        playersTable.setItems(FXCollections.observableArrayList(usuarioDAO.findAllRanking()));
    }

    @FXML
    private void handleBackToMain() {
        AppShell.getInstance().loadView(View.MAIN);
    }
}