module edu.martin.javafx.login.newgeneration {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.martin.javafx.login.newgeneration to javafx.fxml;
    exports edu.martin.javafx.login.newgeneration;
}