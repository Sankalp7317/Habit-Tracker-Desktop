package com.example.habittrackerdesktop.repository;

import com.example.habittrackerdesktop.database.Database;
import com.example.habittrackerdesktop.model.Habit;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HabitRepository {

    public List<Habit> findAll() {

        List<Habit> habits = new ArrayList<>();

        String sql = """
                SELECT h.id,
                       h.name,
                       COALESCE((
                           SELECT completed
                           FROM habit_logs hl
                           WHERE hl.habit_id = h.id
                           AND hl.log_date = ?
                       ),0) AS completed
                FROM habits h
                ORDER BY h.id DESC
                """;

        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, LocalDate.now().toString());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                habits.add(new Habit(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("completed") == 1
                ));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return habits;
    }

    public void save(Habit habit) {

        try (Connection conn = Database.connect()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO habits(name) VALUES(?)");

            ps.setString(1, habit.getName());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void delete(int id) {

        try (Connection conn = Database.connect()) {

            PreparedStatement logs =
                    conn.prepareStatement(
                            "DELETE FROM habit_logs WHERE habit_id=?");

            logs.setInt(1, id);
            logs.executeUpdate();

            PreparedStatement habit =
                    conn.prepareStatement(
                            "DELETE FROM habits WHERE id=?");

            habit.setInt(1, id);
            habit.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void updateCompleted(int habitId, boolean completed) {

        try (Connection conn = Database.connect()) {

            String today = LocalDate.now().toString();

            PreparedStatement check =
                    conn.prepareStatement("""
                            SELECT id
                            FROM habit_logs
                            WHERE habit_id=?
                            AND log_date=?
                            """);

            check.setInt(1, habitId);
            check.setString(2, today);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                PreparedStatement update =
                        conn.prepareStatement("""
                                UPDATE habit_logs
                                SET completed=?
                                WHERE id=?
                                """);

                update.setInt(1, completed ? 1 : 0);
                update.setInt(2, rs.getInt("id"));

                update.executeUpdate();

            } else {

                PreparedStatement insert =
                        conn.prepareStatement("""
                                INSERT INTO habit_logs
                                (habit_id,log_date,completed)
                                VALUES(?,?,?)
                                """);

                insert.setInt(1, habitId);
                insert.setString(2, today);
                insert.setInt(3, completed ? 1 : 0);

                insert.executeUpdate();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}