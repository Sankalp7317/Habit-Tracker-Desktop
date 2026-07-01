package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.model.Habit;
import com.example.habittrackerdesktop.service.HabitService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class DashboardController {

    @FXML
    private VBox habitsContainer;

    private final List<Habit> habits = new ArrayList<>();

    private final HabitService habitService = new HabitService();

    @FXML
    public void initialize() {
        refreshHabits();
    }

    @FXML
    private void onAddHabit() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/add-habit-dialog.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            AddHabitController controller = loader.getController();
            controller.setStage(stage);

            stage.setTitle("Add Habit");
            stage.setScene(scene);
            stage.setResizable(false);

            stage.showAndWait();

            refreshHabits();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshHabits() {

        habits.clear();
        habits.addAll(habitService.getAllHabits());

        loadHabits();
    }

    private void loadHabits() {

        habitsContainer.getChildren().clear();

        for (Habit habit : habits) {

            CheckBox checkBox = new CheckBox(habit.getName());

            checkBox.setSelected(habit.isCompleted());

            checkBox.setStyle(
                    "-fx-font-size:14;" +
                            "-fx-padding:6;"
            );

            checkBox.setOnAction(event -> {
                habit.setCompleted(checkBox.isSelected());

                // We'll save completion state to SQLite later.
            });

            habitsContainer.getChildren().add(checkBox);
        }
    }
}