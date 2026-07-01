package com.example.habittrackerdesktop;

import com.example.habittrackerdesktop.database.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HabitTrackerApplication extends Application {


    @Override
    public void start(Stage stage) throws Exception {
        Database.initialize();

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));

        Scene scene = new Scene(loader.load());

        scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm()
        );

        stage.setTitle("Habit Tracker");

        stage.setWidth(1400);
        stage.setHeight(850);

        stage.setMinWidth(1200);
        stage.setMinHeight(700);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}