package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.online.OnlineClient;
import edu.martin.javafx.login.newgeneration.online.OnlineGameContext;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.application.Platform;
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

    private Button[][] tablero;

    private OnlineClient cliente;
    private String miSimbolo;
    private String simboloRival;

    private boolean miTurno;
    private boolean partidaTerminada;
    private int movimientos;

    @FXML
    private void initialize() {
        tablero = new Button[][]{
                {cell00, cell01, cell02},
                {cell10, cell11, cell12},
                {cell20, cell21, cell22}
        };

        cliente = OnlineGameContext.getClient();
        miSimbolo = OnlineGameContext.getSymbol();
        miTurno = OnlineGameContext.starts();

        if ("X".equals(miSimbolo)) {
            simboloRival = "O";
        } else {
            simboloRival = "X";
        }

        partidaTerminada = false;
        movimientos = 0;

        playerLabel.setText("Eres el jugador " + miSimbolo);
        actualizarTextoTurno();
        actualizarTablero();

        escucharServidor();
    }

    private void escucharServidor() {
        if (cliente == null) {
            statusLabel.setText("Error de conexión");
            return;
        }

        cliente.startListening(mensaje ->
                Platform.runLater(() -> recibirMensajeServidor(mensaje))
        );
    }

    @FXML
    private void handleCellClick(ActionEvent event) {
        if (partidaTerminada || !miTurno) {
            return;
        }

        Button botonPulsado = (Button) event.getSource();

        if (!botonPulsado.getText().isEmpty()) {
            return;
        }

        int[] posicion = buscarPosicion(botonPulsado);

        if (posicion == null) {
            return;
        }

        int fila = posicion[0];
        int columna = posicion[1];

        marcarCasilla(fila, columna, miSimbolo);
        movimientos++;

        if (hayGanador(miSimbolo)) {
            partidaTerminada = true;
            statusLabel.setText("Victoria");
            cliente.sendMessage("WIN|" + fila + "|" + columna);
            bloquearTablero();
            return;
        }

        if (movimientos == 9) {
            partidaTerminada = true;
            statusLabel.setText("Empate");
            cliente.sendMessage("DRAW|" + fila + "|" + columna);
            bloquearTablero();
            return;
        }

        miTurno = false;
        cliente.sendMessage("MOVE|" + fila + "|" + columna);

        actualizarTextoTurno();
        actualizarTablero();
    }

    private void recibirMensajeServidor(String mensaje) {
        String[] partes = mensaje.split("\\|");

        if (mensaje.startsWith("MOVE")) {
            int fila = Integer.parseInt(partes[1]);
            int columna = Integer.parseInt(partes[2]);

            marcarCasilla(fila, columna, simboloRival);
            movimientos++;

            miTurno = true;
            actualizarTextoTurno();
            actualizarTablero();
        }

        if (mensaje.startsWith("WIN")) {
            int fila = Integer.parseInt(partes[1]);
            int columna = Integer.parseInt(partes[2]);

            marcarCasilla(fila, columna, simboloRival);

            partidaTerminada = true;
            statusLabel.setText("Derrota");
            bloquearTablero();
        }

        if (mensaje.startsWith("DRAW")) {
            int fila = Integer.parseInt(partes[1]);
            int columna = Integer.parseInt(partes[2]);

            marcarCasilla(fila, columna, simboloRival);

            partidaTerminada = true;
            statusLabel.setText("Empate");
            bloquearTablero();
        }

        if ("LEAVE".equals(mensaje) || "DISCONNECTED".equals(mensaje)) {
            partidaTerminada = true;
            statusLabel.setText("Victoria. El rival abandonó");
            bloquearTablero();
        }
    }

    @FXML
    private void handleLeaveGame() {
        if (!partidaTerminada) {
            cliente.sendMessage("LEAVE");
            partidaTerminada = true;
            statusLabel.setText("Has abandonado. Derrota");
            bloquearTablero();
        }
    }

    @FXML
    private void handleBackToMain() {
        if (cliente != null) {
            cliente.disconnect();
        }

        OnlineGameContext.clear();
        AppShell.getInstance().loadView(View.MAIN);
    }

    private int[] buscarPosicion(Button boton) {
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                if (tablero[fila][columna] == boton) {
                    return new int[]{fila, columna};
                }
            }
        }

        return null;
    }

    private void marcarCasilla(int fila, int columna, String simbolo) {
        tablero[fila][columna].setText(simbolo);
        tablero[fila][columna].setDisable(true);
    }

    private void actualizarTextoTurno() {
        if (miTurno) {
            statusLabel.setText("Tu turno");
        } else {
            statusLabel.setText("Turno del rival");
        }
    }

    private void actualizarTablero() {
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                Button boton = tablero[fila][columna];

                if (partidaTerminada || !miTurno || !boton.getText().isEmpty()) {
                    boton.setDisable(true);
                } else {
                    boton.setDisable(false);
                }
            }
        }
    }

    private boolean hayGanador(String simbolo) {
        for (int i = 0; i < 3; i++) {
            if (mismaLinea(simbolo, tablero[i][0], tablero[i][1], tablero[i][2])) {
                return true;
            }

            if (mismaLinea(simbolo, tablero[0][i], tablero[1][i], tablero[2][i])) {
                return true;
            }
        }

        return mismaLinea(simbolo, tablero[0][0], tablero[1][1], tablero[2][2])
                || mismaLinea(simbolo, tablero[0][2], tablero[1][1], tablero[2][0]);
    }

    private boolean mismaLinea(String simbolo, Button b1, Button b2, Button b3) {
        return simbolo.equals(b1.getText())
                && simbolo.equals(b2.getText())
                && simbolo.equals(b3.getText());
    }

    private void bloquearTablero() {
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                tablero[fila][columna].setDisable(true);
            }
        }
    }
}