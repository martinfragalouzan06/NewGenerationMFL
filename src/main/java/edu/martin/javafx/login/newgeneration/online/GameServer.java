package edu.martin.javafx.login.newgeneration.online;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class GameServer {

    public static final int PORT = 5000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Servidor online iniciado en el puerto " + PORT);
            System.out.println("Esperando jugadores...");

            while (true) {
                Socket socket = serverSocket.accept();

                System.out.println("Jugador conectado desde " + socket.getInetAddress());

                OnlinePlayerThread playerThread = new OnlinePlayerThread(socket);
                playerThread.start();
            }

        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor online");
            e.printStackTrace();
        }
    }
}