package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class OnlineGameController {

    @FXML
    private Label playerLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Button cell00;

    @FXML
    private Button cell01;

    @FXML
    private Button cell02;

    @FXML
    private Button cell10;

    @FXML
    private Button cell11;

    @FXML
    private Button cell12;

    @FXML
    private Button cell20;

    @FXML
    private Button cell21;

    @FXML
    private Button cell22;

    private Button[][] board;

    @FXML
    private void initialize() {
        board = new Button[][]{
                {cell00, cell01, cell02},
                {cell10, cell11, cell12},
                {cell20, cell21, cell22}
        };

        playerLabel.setText("Jugador online");
        statusLabel.setText("Esperando al rival...");
        disableBoard();
    }

    @FXML
    private void handleCellClick(ActionEvent event) {
        Button selectedCell = (Button) event.getSource();

        if (!selectedCell.getText().isEmpty()) {
            return;
        }

        statusLabel.setText("Jugada seleccionada");
    }

    @FXML
    private void handleResetGame() {
        clearBoard();
        statusLabel.setText("Esperando nueva partida...");
    }

    @FXML
    private void handleBackToMain() {
        AppShell.getInstance().loadView(View.MAIN);
    }

    private void clearBoard() {
        for (Button[] row : board) {
            for (Button cell : row) {
                cell.setText("");
            }
        }
    }

    private void disableBoard() {
        for (Button[] row : board) {
            for (Button cell : row) {
                cell.setDisable(true);
            }
        }
    }
}
