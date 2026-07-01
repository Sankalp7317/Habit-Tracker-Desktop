package com.example.habittrackerdesktop.service;

import com.example.habittrackerdesktop.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class CalendarService {

    public int getCompletedHabits(LocalDate date){

        try(Connection conn = Database.connect()){

            PreparedStatement ps =
                    conn.prepareStatement("""
                        SELECT COUNT(*)
                        FROM habit_logs
                        WHERE log_date=?
                        AND completed=1
                    """);

            ps.setString(1,date.toString());

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;

    }

    public int getTotalHabits(){

        try(Connection conn = Database.connect()){

            PreparedStatement ps =
                    conn.prepareStatement(
                            "SELECT COUNT(*) FROM habits");

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;

    }

}