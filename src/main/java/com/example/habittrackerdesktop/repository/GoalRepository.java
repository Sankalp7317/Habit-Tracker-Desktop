package com.example.habittrackerdesktop.repository;

import com.example.habittrackerdesktop.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GoalRepository {

    public int getGoal(String type){

        try(Connection conn = Database.connect()){

            PreparedStatement ps =
                    conn.prepareStatement(
                            "SELECT target FROM goals WHERE goal_type=?");

            ps.setString(1,type);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt("target");

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;

    }

    public void updateGoal(String type,int value){

        try(Connection conn = Database.connect()){

            PreparedStatement ps =
                    conn.prepareStatement(
                            "UPDATE goals SET target=? WHERE goal_type=?");

            ps.setInt(1,value);
            ps.setString(2,type);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}