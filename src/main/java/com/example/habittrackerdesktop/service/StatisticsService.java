package com.example.habittrackerdesktop.service;

import com.example.habittrackerdesktop.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class StatisticsService {

    public int getTotalHabits() {

        try (Connection conn = Database.connect()) {

            PreparedStatement ps =
                    conn.prepareStatement("SELECT COUNT(*) FROM habits");

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getCompletedToday() {

        try (Connection conn = Database.connect()) {

            PreparedStatement ps = conn.prepareStatement("""
                    SELECT COUNT(*)
                    FROM habit_logs
                    WHERE log_date=?
                    AND completed=1
                    """);

            ps.setString(1, LocalDate.now().toString());

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getCompletionPercentage() {

        int total = getTotalHabits();

        if (total == 0)
            return 0;

        return (getCompletedToday() * 100) / total;
    }

    public Map<String, Integer> getWeeklyActivity() {

        Map<String, Integer> map = new LinkedHashMap<>();

        LocalDate today = LocalDate.now();

        for (int i = 6; i >= 0; i--) {

            LocalDate date = today.minusDays(i);

            String day =
                    date.getDayOfWeek()
                            .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);

            map.put(day, getCompletedForDate(date));

        }

        return map;
    }

    private int getCompletedForDate(LocalDate date) {

        try (Connection conn = Database.connect()) {

            PreparedStatement ps = conn.prepareStatement("""
                    SELECT COUNT(*)
                    FROM habit_logs
                    WHERE log_date=?
                    AND completed=1
                    """);

            ps.setString(1, date.toString());

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}