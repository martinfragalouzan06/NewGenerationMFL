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

            while (true) {
                Socket socket = serverSocket.accept();
                new OnlinePlayerThread(socket).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static synchronized void addPlayer(OnlinePlayerThread player) {
        if (waitingPlayer == null) {
            waitingPlayer = player;
            player.setSymbol("X");
            player.send("WAITING");
        } else {
            OnlinePlayerThread playerOne = waitingPlayer;
            OnlinePlayerThread playerTwo = player;
            waitingPlayer = null;

            playerOne.setOpponent(playerTwo);
            playerTwo.setOpponent(playerOne);

            playerTwo.setSymbol("O");

            playerOne.send("START|X|true");
            playerTwo.send("START|O|false");
        }
    }
}