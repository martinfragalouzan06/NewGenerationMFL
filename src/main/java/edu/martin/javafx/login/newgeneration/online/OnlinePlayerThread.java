package edu.martin.javafx.login.newgeneration.online;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class OnlinePlayerThread extends Thread {

    private final Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    public OnlinePlayerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);

            output.println("CONNECTED");
            System.out.println("Hilo creado para un jugador");

            String message;

            while ((message = input.readLine()) != null) {
                System.out.println("Mensaje recibido: " + message);
                output.println("SERVER_RECEIVED|" + message);
            }

        } catch (IOException e) {
            System.out.println("Un jugador se ha desconectado");
        } finally {
            closeConnection();
        }
    }

    private void closeConnection() {
        try {
            if (input != null) {
                input.close();
            }

            if (output != null) {
                output.close();
            }

            if (socket != null && !socket.isClosed()) {
                socket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}