package org.example.model;

import java.util.ArrayList;

public class Course {
    private final int id;
    private final String title;
    private final int maxSeats;
    private final ArrayList<Student> students;

    public Course(int id, String title, int maxSeats) {
        this.id =  id;
        this.title = title;
        this.maxSeats = maxSeats;
        students = new ArrayList<>();
    }
    public String getTitle() {
        return title;
    }
    @Override
    public String toString() {
        return "id= " + id + ", title= " + title + ", maxSeats= " + maxSeats;
    }
}
