package com.example.habittrackerdesktop.model;

public class Habit {

    private int id;
    private String name;
    private boolean completed;

    public Habit() {}

    public Habit(String name, boolean completed) {
        this.name = name;
        this.completed = completed;
    }

    public Habit(int id, String name, boolean completed) {
        this.id = id;
        this.name = name;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}