package org.example;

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

    public void addStudent(Student student) throws Exception{
        if(!isFull() && !hasStudent(student.getId())){
            students.add(student);
        }else{
            throw new Exception("Course is already full or student is already enrolled");
        }
    }
    void removeStudent(Student student) {
        if(student != null && hasStudent(student.getId())) {
            students.remove(student);
        }
    }
    boolean isFull() {
        return students.size() == maxSeats;
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    boolean hasStudent(int studentId) {
        for(Student s : students){
            if(s.getId() == studentId){
                return true;
            }
        }
        return false;
    }
    @Override
    public String toString() {
        return "id= " + id + ", title= " + title + ", maxSeats= " + maxSeats + ", students= " + students.size();
    }
}
