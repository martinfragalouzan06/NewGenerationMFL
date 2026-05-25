package edu.martin.javafx.login.newgeneration.online;

import java.io.*;
import java.net.Socket;

public class OnlinePlayerThread extends Thread {

    private final Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private OnlinePlayerThread opponent;
    private String symbol;

    public OnlinePlayerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);

            GameServer.addPlayer(this);

            String message;
            while ((message = input.readLine()) != null) {
                if (opponent != null) {
                    opponent.send(message);
                }
            }

        } catch (IOException e) {
            if (opponent != null) {
                opponent.send("LEAVE");
            }
        } finally {
            closeConnection();
        }
    }

    public void send(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    public void setOpponent(OnlinePlayerThread opponent) {
        this.opponent = opponent;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    private void closeConnection() {
        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}