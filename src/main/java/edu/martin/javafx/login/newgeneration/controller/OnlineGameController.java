package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class OnlineGameController {

    @FXML private Label playerLabel;
    @FXML private Label statusLabel;

    @FXML private Button cell00;
    @FXML private Button cell01;
    @FXML private Button cell02;
    @FXML private Button cell10;
    @FXML private Button cell11;
    @FXML private Button cell12;
    @FXML private Button cell20;
    @FXML private Button cell21;
    @FXML private Button cell22;

    private Button[][] board;
    private String mySymbol;
    private boolean myTurn;
    private boolean gameFinished;

    @FXML
    private void initialize() {
        board = new Button[][]{
                {cell00, cell01, cell02},
                {cell10, cell11, cell12},
                {cell20, cell21, cell22}
        };

        mySymbol = "X";
        myTurn = false;
        gameFinished = false;

        playerLabel.setText("Jugador: esperando asignación");
        statusLabel.setText("Esperando rival...");
        setBoardDisabled(true);
    }

    public void configureGame(String symbol, boolean starts) {
        mySymbol = symbol;
        myTurn = starts;
        gameFinished = false;

        playerLabel.setText("Eres el jugador " + mySymbol);
        statusLabel.setText(myTurn ? "Tu turno" : "Turno del rival");

        setBoardDisabled(!myTurn);
    }

    @FXML
    private void handleCellClick(ActionEvent event) {
        if (gameFinished || !myTurn) {
            return;
        }

        Button selectedCell = (Button) event.getSource();

        if (!selectedCell.getText().isEmpty()) {
            return;
        }

        selectedCell.setText(mySymbol);
        selectedCell.setDisable(true);

        myTurn = false;
        statusLabel.setText("Turno del rival");
        setEmptyCellsDisabled(true);

        // Aquí luego enviaremos al servidor: MOVE|fila|columna
    }

    @FXML
    private void handleLeaveGame() {
        gameFinished = true;
        statusLabel.setText("Has abandonado la partida");
        setBoardDisabled(true);

    }

    @FXML
    private void handleBackToMain() {
        AppShell.getInstance().loadView(View.MAIN);
    }

    private void setBoardDisabled(boolean disabled) {
        for (Button[] row : board) {
            for (Button cell : row) {
                cell.setDisable(disabled);
            }
        }
    }

    private void setEmptyCellsDisabled(boolean disabled) {
        for (Button[] row : board) {
            for (Button cell : row) {
                if (cell.getText().isEmpty()) {
                    cell.setDisable(disabled);
                }
            }
        }
    }
}