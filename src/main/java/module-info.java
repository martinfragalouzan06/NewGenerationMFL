module edu.martin.javafx.login.newgeneration {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.martin.javafx.login.newgeneration to javafx.fxml;
    opens edu.martin.javafx.login.newgeneration.controller to javafx.fxml;

    exports edu.martin.javafx.login.newgeneration;
}