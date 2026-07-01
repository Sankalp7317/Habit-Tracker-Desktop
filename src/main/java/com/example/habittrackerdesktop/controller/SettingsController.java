package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.SettingsService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;

public class SettingsController {

    @FXML
    private Spinner<Integer> dailySpinner;

    @FXML
    private Spinner<Integer> weeklySpinner;

    @FXML
    private Spinner<Integer> monthlySpinner;

    @FXML
    private ComboBox<String> themeBox;

    private final SettingsService settingsService = new SettingsService();

    @FXML
    public void initialize() {

        // Spinner ranges
        dailySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 5));

        weeklySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 30));

        monthlySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 2000, 120));

        // Theme options
        themeBox.setItems(FXCollections.observableArrayList(
                "Light",
                "Dark"
        ));

        themeBox.setValue("Light");

        loadSettings();
    }

    private void loadSettings() {

        dailySpinner.getValueFactory().setValue(
                settingsService.getDailyGoal());

        weeklySpinner.getValueFactory().setValue(
                settingsService.getWeeklyGoal());

        monthlySpinner.getValueFactory().setValue(
                settingsService.getMonthlyGoal());

    }

    @FXML
    private void saveGoals() {

        try {

            settingsService.saveGoals(
                    dailySpinner.getValue(),
                    weeklySpinner.getValue(),
                    monthlySpinner.getValue()
            );

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Settings");

            alert.setHeaderText(null);

            alert.setContentText("Goals saved successfully!");

            alert.showAndWait();

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");

            alert.setHeaderText(null);

            alert.setContentText(e.getMessage());

            alert.showAndWait();

        }

    }

}