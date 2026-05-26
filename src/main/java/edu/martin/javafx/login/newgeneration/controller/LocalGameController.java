package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LocalGameController {

    @FXML private Label statusLabel;
    @FXML private Button cell00, cell01, cell02, cell10, cell11, cell12, cell20, cell21, cell22;

    private Button[][] board;
    private String currentPlayer;
    private boolean gameOver;
    private int moves;

    @FXML
    private void initialize() {
        board = new Button[][]{
                {cell00, cell01, cell02},
                {cell10, cell11, cell12},
                {cell20, cell21, cell22}
        };

        resetGame();
    }

    @FXML
    private void handleCellClick(ActionEvent event) {
        if (gameOver) return;

        Button selectedCell = (Button) event.getSource();

        if (!selectedCell.getText().isEmpty()) return;

        selectedCell.setText(currentPlayer);
        selectedCell.getStyleClass().removeAll("x-cell", "o-cell");

        if (currentPlayer.equals("X")) {
            selectedCell.getStyleClass().add("x-cell");
        } else {
            selectedCell.getStyleClass().add("o-cell");
        }

        moves++;

        if (hasWinner()) {
            statusLabel.setText("Gana el jugador " + currentPlayer);
            gameOver = true;
            return;
        }

        if (moves == 9) {
            statusLabel.setText("Empate");
            gameOver = true;
            return;
        }

        changeTurn();
    }

    @FXML
    private void handleResetGame() {
        resetGame();
    }

    @FXML
    private void handleBackToMain() {
        AppShell.getInstance().loadView(View.MAIN);
    }

    private void resetGame() {
        currentPlayer = "X";
        gameOver = false;
        moves = 0;
        statusLabel.setText("Turno del jugador X");

        for (Button[] row : board) {
            for (Button cell : row) {
                cell.setText("");
                cell.setDisable(false);
                cell.getStyleClass().removeAll("x-cell", "o-cell");
            }
        }
    }

    private void changeTurn() {
        currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        statusLabel.setText("Turno del jugador " + currentPlayer);
    }

    private boolean hasWinner() {
        for (int i = 0; i < 3; i++) {
            if (sameCells(board[i][0], board[i][1], board[i][2])) return true;
            if (sameCells(board[0][i], board[1][i], board[2][i])) return true;
        }

        return sameCells(board[0][0], board[1][1], board[2][2])
                || sameCells(board[0][2], board[1][1], board[2][0]);
    }

    private boolean sameCells(Button first, Button second, Button third) {
        return !first.getText().isEmpty()
                && first.getText().equals(second.getText())
                && first.getText().equals(third.getText());
    }
}