module com.example.habittrackerdesktop {

    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;
    requires java.prefs;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;

    opens com.example.habittrackerdesktop to javafx.fxml;
    opens com.example.habittrackerdesktop.controller to javafx.fxml;

    exports com.example.habittrackerdesktop;
    exports com.example.habittrackerdesktop.controller;
}