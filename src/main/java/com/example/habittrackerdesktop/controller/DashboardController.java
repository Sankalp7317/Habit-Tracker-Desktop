package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.model.Habit;
import com.example.habittrackerdesktop.service.HabitService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import com.example.habittrackerdesktop.util.AlertUtil;

import java.util.ArrayList;
import java.util.List;

public class DashboardController {

    @FXML
    private VBox habitsContainer;

    @FXML
    private Label progressLabel;

    @FXML
    private Label completedLabel;

    @FXML
    private Label streakLabel;

    @FXML
    private ProgressBar progressBar;

    private final HabitService habitService = new HabitService();

    private final List<Habit> habits = new ArrayList<>();

    @FXML
    public void initialize() {
        refreshHabits();
    }

    @FXML
    private void onAddHabit() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/add-habit-dialog.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            AddHabitController controller = loader.getController();

            controller.setStage(stage);

            stage.setTitle("Add Habit");
            stage.setResizable(false);
            stage.setScene(scene);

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
        updateStatistics();

    }

    private void updateStatistics() {

        int total = habits.size();
        int completed = 0;

        for (Habit habit : habits) {

            if (habit.isCompleted()) {
                completed++;
            }

        }

        completedLabel.setText(completed + " / " + total + " Completed");

        if (total == 0) {

            progressLabel.setText("0%");
            progressBar.setProgress(0);

        } else {

            double progress = (double) completed / total;

            progressBar.setProgress(progress);

            progressLabel.setText((int) (progress * 100) + "%");

        }

        // Temporary streak
        streakLabel.setText("🔥 " + completed + " Day Streak");

    }

    private void loadHabits() {

        habitsContainer.getChildren().clear();

        for (Habit habit : habits) {

            VBox card = new VBox();
            card.setSpacing(10);
            card.getStyleClass().add("habit-card");

            HBox topRow = new HBox(10);

            CheckBox checkBox = new CheckBox(habit.getName());
            checkBox.getStyleClass().add("habit-checkbox");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Button editButton = new Button("✏");
            Button deleteButton = new Button("🗑");

            editButton.getStyleClass().add("icon-button");
            deleteButton.getStyleClass().add("delete-button");

            topRow.getChildren().addAll(
                    checkBox,
                    spacer,
                    editButton,
                    deleteButton
            );

            Label subtitle = new Label("Daily Habit");
            subtitle.getStyleClass().add("habit-subtitle");

            checkBox.setSelected(habit.isCompleted());

            checkBox.setOnAction(e -> {

                habit.setCompleted(checkBox.isSelected());

                habitService.toggleHabit(habit);

                updateStatistics();

            });

            deleteButton.setOnAction(e -> {

                boolean confirmed = AlertUtil.confirm(
                        "Delete Habit",
                        "Are you sure you want to delete \"" + habit.getName() + "\"?"
                );

                if (confirmed) {

                    habitService.deleteHabit(habit.getId());

                    refreshHabits();

                    AlertUtil.success("Habit deleted successfully.");

                }

            });

            editButton.setOnAction(e -> {

                System.out.println("Edit Habit: " + habit.getName());

            });

            card.getChildren().addAll(
                    topRow,
                    subtitle
            );

            habitsContainer.getChildren().add(card);

        }

    }

}