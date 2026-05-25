package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.online.OnlineClient;
import edu.martin.javafx.login.newgeneration.online.OnlineGameContext;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class OnlineLobbyController {

    @FXML private Label statusLabel;
    @FXML private Button searchButton;

    private OnlineClient onlineClient;

    @FXML
    private void handleSearchGame() {
        searchButton.setDisable(true);
        statusLabel.setText("Conectando...");

        Thread thread = new Thread(() -> {
            try {
                onlineClient = new OnlineClient();
                onlineClient.connect();

                onlineClient.startListening(message -> Platform.runLater(() -> handleServerMessage(message)));

            } catch (Exception e) {
                Platform.runLater(() -> {
                    statusLabel.setText("No se pudo conectar con el servidor");
                    searchButton.setDisable(false);
                });
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    private void handleServerMessage(String message) {
        if ("WAITING".equals(message)) {
            statusLabel.setText("Conectado. Esperando otro jugador...");
            return;
        }

        if (message.startsWith("START")) {
            String[] parts = message.split("\\|");
            String symbol = parts[1];
            boolean starts = Boolean.parseBoolean(parts[2]);

            OnlineGameContext.setGame(onlineClient, symbol, starts);
            AppShell.getInstance().loadView(View.ONLINE_GAME);
        }
    }

    @FXML
    private void handleBackToMain() {
        if (onlineClient != null) {
            onlineClient.disconnect();
        }

        AppShell.getInstance().loadView(View.MAIN);
    }
}