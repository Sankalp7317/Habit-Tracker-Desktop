package com.example.habittrackerdesktop.service;

import com.example.habittrackerdesktop.database.Database;
import com.example.habittrackerdesktop.repository.GoalRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class GoalService {

    private final GoalRepository repository =
            new GoalRepository();

    public int getDailyGoal(){
        return repository.getGoal("DAILY");
    }

    public int getWeeklyGoal(){
        return repository.getGoal("WEEKLY");
    }

    public int getMonthlyGoal(){
        return repository.getGoal("MONTHLY");
    }

    public void updateGoal(String type,int value){
        repository.updateGoal(type,value);
    }

    public int getCompletedToday(){
        return countBetween(
                LocalDate.now(),
                LocalDate.now());
    }

    public int getCompletedThisWeek(){

        LocalDate start =
                LocalDate.now()
                        .with(DayOfWeek.MONDAY);

        return countBetween(start,
                LocalDate.now());

    }

    public int getCompletedThisMonth(){

        LocalDate start =
                LocalDate.now().withDayOfMonth(1);

        return countBetween(start,
                LocalDate.now());

    }

    private int countBetween(LocalDate start,
                             LocalDate end){

        try(Connection conn = Database.connect()){

            PreparedStatement ps =
                    conn.prepareStatement("""

                    SELECT COUNT(*)

                    FROM habit_logs

                    WHERE completed=1

                    AND log_date BETWEEN ? AND ?

                    """);

            ps.setString(1,start.toString());
            ps.setString(2,end.toString());

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;

    }

}