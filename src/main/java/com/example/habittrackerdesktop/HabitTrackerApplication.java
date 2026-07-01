package com.example.habittrackerdesktop;

import com.example.habittrackerdesktop.database.Database;
import com.example.habittrackerdesktop.util.ThemeManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HabitTrackerApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Database.initialize();

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/fxml/main.fxml"));

        Scene scene = new Scene(loader.load(),1400,850);

        ThemeManager.applyTheme(scene);

        stage.setTitle("Habit Tracker");

        stage.setMinWidth(1200);
        stage.setMinHeight(800);

        stage.setScene(scene);

        stage.show();

    }

    public static void main(String[] args) {

        launch();

    }

}