package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.online.OnlineClient;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class OnlineLobbyController {

    @FXML
    private Label statusLabel;

    private OnlineClient onlineClient;

    @FXML
    private void handleSearchGame() {
        statusLabel.setText("Conectando con el servidor...");

        Thread connectionThread = new Thread(() -> {
            try {
                onlineClient = new OnlineClient();
                onlineClient.connect();

                String message = onlineClient.readMessage();

                Platform.runLater(() -> {
                    if ("CONNECTED".equals(message)) {
                        statusLabel.setText("Conectado. Esperando otro jugador...");
                    } else {
                        statusLabel.setText("Respuesta desconocida del servidor");
                    }
                });

            } catch (Exception e) {
                Platform.runLater(() ->
                        statusLabel.setText("No se pudo conectar con el servidor")
                );
                e.printStackTrace();
            }
        });

        connectionThread.setDaemon(true);
        connectionThread.start();
    }

    @FXML
    private void handleBackToMain() {
        if (onlineClient != null) {
            onlineClient.disconnect();
        }

        AppShell.getInstance().loadView(View.MAIN);
    }
}