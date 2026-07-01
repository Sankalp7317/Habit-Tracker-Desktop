package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.GoalService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class GoalsController {

    @FXML
    private ProgressBar dailyProgress;

    @FXML
    private ProgressBar weeklyProgress;

    @FXML
    private ProgressBar monthlyProgress;

    @FXML
    private Label dailyLabel;

    @FXML
    private Label weeklyLabel;

    @FXML
    private Label monthlyLabel;

    private final GoalService service = new GoalService();

    @FXML
    public void initialize() {

        loadGoals();

    }

    private void loadGoals() {

        int dailyCompleted = service.getCompletedToday();
        int dailyGoal = service.getDailyGoal();

        dailyLabel.setText(dailyCompleted + " / " + dailyGoal);
        dailyProgress.setProgress(
                dailyGoal == 0 ? 0 : (double) dailyCompleted / dailyGoal
        );

        int weeklyCompleted = service.getCompletedThisWeek();
        int weeklyGoal = service.getWeeklyGoal();

        weeklyLabel.setText(weeklyCompleted + " / " + weeklyGoal);
        weeklyProgress.setProgress(
                weeklyGoal == 0 ? 0 : (double) weeklyCompleted / weeklyGoal
        );

        int monthlyCompleted = service.getCompletedThisMonth();
        int monthlyGoal = service.getMonthlyGoal();

        monthlyLabel.setText(monthlyCompleted + " / " + monthlyGoal);
        monthlyProgress.setProgress(
                monthlyGoal == 0 ? 0 : (double) monthlyCompleted / monthlyGoal
        );

    }

}