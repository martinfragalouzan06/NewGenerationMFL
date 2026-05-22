package edu.martin.javafx.login.newgeneration.online;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class OnlineClient {

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    public void connect() throws IOException {
        socket = new Socket("localhost", GameServer.PORT);
        input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        output = new PrintWriter(socket.getOutputStream(), true);
    }

    public String readMessage() throws IOException {
        return input.readLine();
    }

    public void sendMessage(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    public void disconnect() {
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