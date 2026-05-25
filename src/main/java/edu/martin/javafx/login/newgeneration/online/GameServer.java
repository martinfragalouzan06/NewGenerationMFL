package edu.martin.javafx.login.newgeneration.online;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class GameServer {

    public static final int PORT = 5000;

    private static OnlinePlayerThread waitingPlayer;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor online iniciado en el puerto " + PORT);
            System.out.println("Esperando jugadores...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Jugador conectado desde " + socket.getInetAddress());

                OnlinePlayerThread player = new OnlinePlayerThread(socket);
                player.start();
            }

        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor online");
            e.printStackTrace();
        }
    }

    public static synchronized void addPlayer(OnlinePlayerThread player) {
        if (waitingPlayer == null) {
            waitingPlayer = player;
            waitingPlayer.send("WAITING");
            System.out.println("Jugador esperando rival");
        } else {
            OnlinePlayerThread playerOne = waitingPlayer;
            OnlinePlayerThread playerTwo = player;

            waitingPlayer = null;

            playerOne.setOpponent(playerTwo);
            playerTwo.setOpponent(playerOne);

            playerOne.send("START|X|true");
            playerTwo.send("START|O|false");

            System.out.println("Partida creada: jugador X contra jugador O");
        }
    }
}