package edu.martin.javafx.login.newgeneration.util;

import edu.martin.javafx.login.newgeneration.model.Usuario;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AppShell {

    private static AppShell instance;

    private Stage primaryStage;
    private final Map<View, Object> controllers = new HashMap<>();

    private Usuario currentUser;

    private AppShell() {
    }

    public static AppShell getInstance() {
        if (instance == null) {
            instance = new AppShell();
        }

        return instance;
    }

    public void init(Stage stage) {
        this.primaryStage = stage;

        Scene scene = new Scene(new javafx.scene.layout.VBox(), 520, 380);
        addStylesheet(scene);

        Image icon = new Image(getClass().getResourceAsStream("/imagenes/NewGenerationMFL_Logo.png"));
        primaryStage.getIcons().add(icon);

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
    }

    public Object loadView(View view) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(view.getFxmlPath()));
            Parent root = loader.load();

            primaryStage.setTitle(view.getTitle());
            primaryStage.getScene().setRoot(root);
            addStylesheet(primaryStage.getScene());

            if (view == View.ADMIN_USERS) {
                primaryStage.setResizable(true);
                primaryStage.setWidth(1120);
                primaryStage.setHeight(650);
            } else {
                primaryStage.setResizable(false);
                primaryStage.sizeToScene();
            }

            primaryStage.centerOnScreen();
            primaryStage.show();

            Object controller = loader.getController();
            controllers.put(view, controller);

            return controller;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void addStylesheet(Scene scene) {
        String css = getClass().getResource("/css/estilos.css").toExternalForm();

        if (!scene.getStylesheets().contains(css)) {
            scene.getStylesheets().add(css);
        }
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public Usuario getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(Usuario currentUser) {
        this.currentUser = currentUser;
    }
}