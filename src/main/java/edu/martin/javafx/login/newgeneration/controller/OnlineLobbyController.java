package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class OnlineLobbyController {

    @FXML
    private Label statusLabel;

    @FXML
    private void handleSearchGame() {
        statusLabel.setText("Buscando partida...");
    }

    @FXML
    private void handleBackToMain() {
        AppShell.getInstance().loadView(View.MAIN);
    }
}