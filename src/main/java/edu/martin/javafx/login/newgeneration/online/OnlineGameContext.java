package edu.martin.javafx.login.newgeneration.online;

public class OnlineGameContext {

    private static OnlineClient client;
    private static String symbol;
    private static boolean starts;

    private OnlineGameContext() {
    }

    public static void setGame(OnlineClient onlineClient, String playerSymbol, boolean playerStarts) {
        client = onlineClient;
        symbol = playerSymbol;
        starts = playerStarts;
    }

    public static OnlineClient getClient() {
        return client;
    }

    public static String getSymbol() {
        return symbol;
    }

    public static boolean starts() {
        return starts;
    }

    public static void clear() {
        client = null;
        symbol = null;
        starts = false;
    }
}