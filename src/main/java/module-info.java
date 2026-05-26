module edu.martin.javafx.login.newgeneration {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.logging;

    opens edu.martin.javafx.login.newgeneration to javafx.fxml;
    opens edu.martin.javafx.login.newgeneration.controller to javafx.fxml;
    opens edu.martin.javafx.login.newgeneration.model to javafx.base;

    exports edu.martin.javafx.login.newgeneration;
}