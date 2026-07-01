package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.SettingsService;
import com.example.habittrackerdesktop.util.AlertUtil;
import com.example.habittrackerdesktop.util.ThemeManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.application.Platform;

public class SettingsController {

    @FXML
    private Spinner<Integer> dailySpinner;

    @FXML
    private Spinner<Integer> weeklySpinner;

    @FXML
    private Spinner<Integer> monthlySpinner;

    @FXML
    private ComboBox<String> themeBox;

    private final SettingsService settingsService =
            new SettingsService();

    @FXML
    public void initialize() {

        dailySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,100,5));

        weeklySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,500,30));

        monthlySpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,2000,120));

        themeBox.setItems(
                FXCollections.observableArrayList(
                        "Light",
                        "Dark"
                )
        );

        String currentTheme =
                ThemeManager.getTheme();

        themeBox.setValue(
                currentTheme.substring(0,1).toUpperCase()
                        + currentTheme.substring(1)
        );

        themeBox.setOnAction(e -> {

            javafx.application.Platform.runLater(() -> {

                Scene scene = themeBox.getScene();

                ThemeManager.setTheme(
                        scene,
                        themeBox.getValue().toLowerCase()
                );

            });

        });

        loadSettings();

    }

    private void loadSettings(){

        dailySpinner.getValueFactory().setValue(
                settingsService.getDailyGoal());

        weeklySpinner.getValueFactory().setValue(
                settingsService.getWeeklyGoal());

        monthlySpinner.getValueFactory().setValue(
                settingsService.getMonthlyGoal());

    }

    @FXML
    private void saveGoals(){

        try{

            settingsService.saveGoals(

                    dailySpinner.getValue(),

                    weeklySpinner.getValue(),

                    monthlySpinner.getValue()

            );

            AlertUtil.success(
                    "Goals saved successfully!");

        }

        catch(Exception e){

            AlertUtil.error(
                    e.getMessage());

        }

    }

}