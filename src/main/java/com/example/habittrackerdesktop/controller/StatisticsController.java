package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.StatisticsService;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.util.Map;

public class StatisticsController {

    @FXML
    private Label completionLabel;

    @FXML
    private Label currentStreakLabel;

    @FXML
    private Label longestStreakLabel;

    @FXML
    private Label totalHabitsLabel;

    @FXML
    private Label todayCompletedLabel;

    @FXML
    private BarChart<String, Number> weeklyChart;

    private final StatisticsService service =
            new StatisticsService();

    @FXML
    public void initialize() {

        loadStatistics();

    }

    private void loadStatistics() {

        completionLabel.setText(
                service.getCompletionPercentage() + "%");

        totalHabitsLabel.setText(
                String.valueOf(service.getTotalHabits()));

        todayCompletedLabel.setText(
                String.valueOf(service.getCompletedToday()));

        // Placeholder until we build streak engine
        currentStreakLabel.setText("0");

        longestStreakLabel.setText("0");

        loadChart();

    }

    private void loadChart() {

        weeklyChart.getData().clear();

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        for (Map.Entry<String, Integer> entry :
                service.getWeeklyActivity().entrySet()) {

            series.getData().add(
                    new XYChart.Data<>(
                            entry.getKey(),
                            entry.getValue()
                    )
            );

        }

        weeklyChart.getData().add(series);

    }

}