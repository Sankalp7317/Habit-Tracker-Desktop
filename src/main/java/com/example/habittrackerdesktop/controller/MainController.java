package com.example.habittrackerdesktop.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;

import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane contentPane;

    @FXML
    public void initialize() {
        showDashboard();
    }

    @FXML
    private void showDashboard() {
        loadPage("/fxml/dashboard.fxml");
    }

    @FXML
    private void showCalendar() {
        loadPage("/fxml/calendar.fxml");
    }

    @FXML
    private void showStatistics() {
        loadPage("/fxml/statistics.fxml");
    }

    @FXML
    private void showGoals() {

        loadPage("/fxml/goals.fxml");

    }

    @FXML
    private void showSettings() {

        loadPage("/fxml/settings.fxml");

    }

    private void loadPage(String fxmlFile) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlFile));

            Node page = loader.load();

            contentPane.setCenter(page);

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}