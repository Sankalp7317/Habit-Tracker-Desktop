package com.example.habittrackerdesktop.service;

import com.example.habittrackerdesktop.repository.GoalRepository;

public class SettingsService {

    private final GoalRepository goalRepository = new GoalRepository();

    /* ---------- Load Goals ---------- */

    public int getDailyGoal() {
        return goalRepository.getGoal("DAILY");
    }

    public int getWeeklyGoal() {
        return goalRepository.getGoal("WEEKLY");
    }

    public int getMonthlyGoal() {
        return goalRepository.getGoal("MONTHLY");
    }

    /* ---------- Save Goals ---------- */

    public void saveGoals(int daily, int weekly, int monthly) {

        if (daily < 1 || weekly < 1 || monthly < 1) {
            throw new IllegalArgumentException("Goals must be greater than 0.");
        }

        goalRepository.updateGoal("DAILY", daily);
        goalRepository.updateGoal("WEEKLY", weekly);
        goalRepository.updateGoal("MONTHLY", monthly);
    }

}