package com.example.habittrackerdesktop.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:habittracker.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() {

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
            CREATE TABLE IF NOT EXISTS habits(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                created_at TEXT DEFAULT CURRENT_DATE
            )
        """);

            stmt.execute("""
            CREATE TABLE IF NOT EXISTS habit_logs(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                habit_id INTEGER NOT NULL,
                log_date TEXT NOT NULL,
                completed INTEGER NOT NULL,
                FOREIGN KEY(habit_id) REFERENCES habits(id)
            )
        """);

            stmt.execute("""
            CREATE TABLE IF NOT EXISTS goals(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                goal_type TEXT UNIQUE NOT NULL,
                target INTEGER NOT NULL
            )
        """);

            stmt.execute("""
            INSERT OR IGNORE INTO goals(goal_type,target)
            VALUES
            ('DAILY',5),
            ('WEEKLY',30),
            ('MONTHLY',120)
        """);

            System.out.println("Database Ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}