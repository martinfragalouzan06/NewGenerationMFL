package edu.martin.javafx.login.newgeneration.util;

public enum View {

    LOGIN("/fxml/login_view.fxml", "New Generation MFL"),
    REGISTER("/fxml/register_view.fxml", "Registro - New Generation MFL"),
    MAIN("/fxml/main_view.fxml", "New Generation MFL"),
    LOCAL_GAME("/fxml/local_game_view.fxml", "1 vs 1 - New Generation MFL"),
    ONLINE_LOBBY("/fxml/online_lobby_view.fxml", "Jugar online - New Generation MFL"),
    ONLINE_GAME("/fxml/online_game_view.fxml", "Partida online - New Generation MFL"),
    TOP_PLAYERS("/fxml/top_player_view.fxml", "Top jugadores - New Generation MFL"),
    ADMIN_USERS("/fxml/admin_users_view.fxml", "Administración - New Generation MFL");

    private final String fxmlPath;
    private final String title;

    View(String fxmlPath, String title) {
        this.fxmlPath = fxmlPath;
        this.title = title;
    }

    public String getFxmlPath() { return fxmlPath; }
    public String getTitle() { return title; }
}