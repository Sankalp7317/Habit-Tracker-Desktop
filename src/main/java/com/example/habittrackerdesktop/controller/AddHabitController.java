package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.HabitService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddHabitController {

    @FXML
    private TextField habitNameField;

    private Stage stage;

    private final HabitService habitService = new HabitService();

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void onSave() {

        String name = habitNameField.getText().trim();

        if (name.isEmpty()) {
            habitNameField.requestFocus();
            return;
        }

        habitService.addHabit(name);

        stage.close();
    }

    @FXML
    private void onCancel() {

        stage.close();

    }
}