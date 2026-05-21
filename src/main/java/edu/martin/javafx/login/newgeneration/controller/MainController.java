package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private Label messageLabel;

    @FXML
    private void handlePlayOnline() {
        messageLabel.setText("Próximamente: jugar online");
    }

    @FXML
    private void handleLocalGame() {
        AppShell.getInstance().loadView(View.LOCAL_GAME);
    }

    @FXML
    private void handleTopPlayers() {
        messageLabel.setText("Próximamente: top de jugadores");
    }

    @FXML
    private void handleExit() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Salir");
        alert.setHeaderText(null);
        alert.setContentText("Hasta pronto!");
        alert.showAndWait();

        Stage stage = (Stage) messageLabel.getScene().getWindow();
        stage.close();
    }
}