package com.example.habittrackerdesktop.repository;

import com.example.habittrackerdesktop.database.Database;
import com.example.habittrackerdesktop.model.Habit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HabitRepository {

    public void save(Habit habit) {

        try (Connection conn = Database.connect()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO habits(name, completed) VALUES(?, ?)");

            ps.setString(1, habit.getName());
            ps.setInt(2, habit.isCompleted() ? 1 : 0);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Habit> findAll() {

        List<Habit> habits = new ArrayList<>();

        try (Connection conn = Database.connect()) {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM habits ORDER BY id DESC");

            while (rs.next()) {

                habits.add(
                        new Habit(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getInt("completed") == 1
                        )
                );

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return habits;
    }
}