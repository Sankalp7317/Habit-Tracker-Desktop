module com.example.habittrackerdesktop {

    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires java.sql;

    opens com.example.habittrackerdesktop to javafx.fxml;
    opens com.example.habittrackerdesktop.controller to javafx.fxml;

    exports com.example.habittrackerdesktop;
    exports com.example.habittrackerdesktop.controller;
}