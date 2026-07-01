package com.example.habittrackerdesktop.service;

import com.example.habittrackerdesktop.model.Habit;
import com.example.habittrackerdesktop.repository.HabitRepository;

import java.util.List;

public class HabitService {

    private final HabitRepository repository =
            new HabitRepository();

    public void addHabit(String name){

        repository.save(new Habit(name,false));

    }

    public List<Habit> getAllHabits(){

        return repository.findAll();

    }

    public void deleteHabit(int id){

        repository.delete(id);

    }

    public void toggleHabit(Habit habit){

        repository.updateCompleted(
                habit.getId(),
                habit.isCompleted()
        );

    }

}