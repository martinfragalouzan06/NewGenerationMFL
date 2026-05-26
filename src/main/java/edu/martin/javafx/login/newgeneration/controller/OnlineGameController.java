package edu.martin.javafx.login.newgeneration.controller;

import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.online.OnlineClient;
import edu.martin.javafx.login.newgeneration.online.OnlineGameContext;
import edu.martin.javafx.login.newgeneration.service.UsuarioService;
import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.sql.SQLException;

public class OnlineGameController {

    @FXML private Label playerLabel;
    @FXML private Label statusLabel;
    @FXML private Button cell00, cell01, cell02, cell10, cell11, cell12, cell20, cell21, cell22;

    private Button[][] tablero;
    private OnlineClient cliente;
    private String miSimbolo;
    private String simboloRival;
    private boolean miTurno;
    private boolean partidaTerminada;
    private boolean puntoSumado;
    private int movimientos;

    private final UsuarioService usuarioService = new UsuarioService();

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
        simboloRival = "X".equals(miSimbolo) ? "O" : "X";
        partidaTerminada = false;
        puntoSumado = false;
        movimientos = 0;

        playerLabel.setText("Eres el jugador " + miSimbolo);
        actualizarTextoTurno();
        actualizarTablero();

        cliente.setOnMessage(msg -> Platform.runLater(() -> recibirMensaje(msg)));
    }

    @FXML
    private void handleCellClick(ActionEvent event) {
        if (partidaTerminada || !miTurno) return;

        Button boton = (Button) event.getSource();
        if (!boton.getText().isEmpty()) return;

        int[] pos = buscarPosicion(boton);
        int fila = pos[0];
        int col = pos[1];

        marcarCasilla(fila, col, miSimbolo);
        movimientos++;

        if (hayGanador(miSimbolo)) {
            partidaTerminada = true;
            statusLabel.setText("Victoria");
            sumarVictoriaUsuarioActual();
            cliente.sendMessage("WIN|" + fila + "|" + col);
            bloquearTablero();
            return;
        }

        if (movimientos == 9) {
            partidaTerminada = true;
            statusLabel.setText("Empate");
            cliente.sendMessage("DRAW|" + fila + "|" + col);
            bloquearTablero();
            return;
        }

        miTurno = false;
        cliente.sendMessage("MOVE|" + fila + "|" + col);
        actualizarTextoTurno();
        actualizarTablero();
    }

    private void recibirMensaje(String mensaje) {
        if (partidaTerminada && ("LEAVE".equals(mensaje) || "DISCONNECTED".equals(mensaje))) {
            return;
        }

        if (mensaje.startsWith("MOVE")) {
            String[] p = mensaje.split("\\|");
            marcarCasilla(Integer.parseInt(p[1]), Integer.parseInt(p[2]), simboloRival);
            movimientos++;
            miTurno = true;
            actualizarTextoTurno();
            actualizarTablero();

        } else if (mensaje.startsWith("WIN")) {
            String[] p = mensaje.split("\\|");
            marcarCasilla(Integer.parseInt(p[1]), Integer.parseInt(p[2]), simboloRival);
            partidaTerminada = true;
            statusLabel.setText("Derrota");
            bloquearTablero();

        } else if (mensaje.startsWith("DRAW")) {
            String[] p = mensaje.split("\\|");
            marcarCasilla(Integer.parseInt(p[1]), Integer.parseInt(p[2]), simboloRival);
            partidaTerminada = true;
            statusLabel.setText("Empate");
            bloquearTablero();

        } else if ("LEAVE".equals(mensaje) || "DISCONNECTED".equals(mensaje)) {
            partidaTerminada = true;
            statusLabel.setText("Victoria. El rival abandonó");
            sumarVictoriaUsuarioActual();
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
        if (cliente != null) cliente.disconnect();
        OnlineGameContext.clear();
        AppShell.getInstance().loadView(View.MAIN);
    }

    private void sumarVictoriaUsuarioActual() {
        if (puntoSumado) return;

        Usuario usuario = AppShell.getInstance().getCurrentUser();
        if (usuario == null) return;

        try {
            usuarioService.sumarVictoria(usuario);
            puntoSumado = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private int[] buscarPosicion(Button boton) {
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (tablero[f][c] == boton) return new int[]{f, c};
            }
        }
        return new int[]{0, 0};
    }

    private void marcarCasilla(int fila, int col, String simbolo) {
        tablero[fila][col].setText(simbolo);
        tablero[fila][col].setDisable(true);
    }

    private void actualizarTextoTurno() {
        statusLabel.setText(miTurno ? "Tu turno" : "Turno del rival");
    }

    private void actualizarTablero() {
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                Button b = tablero[f][c];
                b.setDisable(partidaTerminada || !miTurno || !b.getText().isEmpty());
            }
        }
    }

    private boolean hayGanador(String s) {
        for (int i = 0; i < 3; i++) {
            if (linea(s, tablero[i][0], tablero[i][1], tablero[i][2])) return true;
            if (linea(s, tablero[0][i], tablero[1][i], tablero[2][i])) return true;
        }

        return linea(s, tablero[0][0], tablero[1][1], tablero[2][2])
                || linea(s, tablero[0][2], tablero[1][1], tablero[2][0]);
    }

    private boolean linea(String s, Button b1, Button b2, Button b3) {
        return s.equals(b1.getText()) && s.equals(b2.getText()) && s.equals(b3.getText());
    }

    private void bloquearTablero() {
        for (Button[] fila : tablero) {
            for (Button b : fila) b.setDisable(true);
        }
    }
}