package org.example;

import java.util.ArrayList;

public class Course {
    int id;
    String title;
    int maxSeats;
    ArrayList<Student> students;

    public Course(int id, String title, int maxSeats) {
        this.id =  id;
        this.title = title;
        this.maxSeats = maxSeats;
        students = new ArrayList<>();
    }

    public void addStudent(Student student) throws Exception{
        if(!isFull()){
            students.add(student);
        }else{
            throw new Exception("Course is already full");
        }
    };
    void removeStudent(Student student) {

    };
    boolean isFull() {
        return students.size() == maxSeats;
    }
    boolean hasStudent(int studentId) {
        for(Student s : students){
            if(s.getId() == studentId){
                return true;
            }
        }
        return false;
    }
    public int getId() {
        return id;
    }
    @Override
    public String toString() {
        return super.toString();
    }
}
