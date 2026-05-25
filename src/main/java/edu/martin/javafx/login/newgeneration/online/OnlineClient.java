package edu.martin.javafx.login.newgeneration.online;

import java.io.*;
import java.net.Socket;
import java.util.function.Consumer;

public class OnlineClient {
    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private Consumer<String> onMessage;

    public void connect() throws IOException {
        socket = new Socket("localhost", GameServer.PORT);
        input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        output = new PrintWriter(socket.getOutputStream(), true);
    }

    public void startListening() {
        Thread thread = new Thread(() -> {
            try {
                String message;
                while ((message = input.readLine()) != null) {
                    Consumer<String> handler = onMessage;
                    if (handler != null) handler.accept(message);
                }
            } catch (IOException e) {
                Consumer<String> handler = onMessage;
                if (handler != null) handler.accept("DISCONNECTED");
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    public void setOnMessage(Consumer<String> onMessage) {
        this.onMessage = onMessage;
    }

    public void sendMessage(String message) {
        if (output != null) output.println(message);
    }

    public void disconnect() {
        try {
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}