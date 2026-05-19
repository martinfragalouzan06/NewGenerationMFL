package edu.martin.javafx.login.newgeneration;

import edu.martin.javafx.login.newgeneration.util.AppShell;
import edu.martin.javafx.login.newgeneration.util.View;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        AppShell.getInstance().init(stage);
        AppShell.getInstance().loadView(View.LOGIN);
    }

    public static void main(String[] args) {
        launch();
    }
}