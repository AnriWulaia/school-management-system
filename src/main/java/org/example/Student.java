package org.example;

import java.util.ArrayList;

public class Student {
    int id;
    String name;
    String email;
    ArrayList<Course> enrolledCourses;

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.enrolledCourses = new ArrayList<>();
    }
    public void enroll(Course course) {
        if (!isEnrolled(course.getId()) && canEnrollMore()) {
            enrolledCourses.add(course);
            System.out.println("Course " + course.getId() + " is enrolled");
        }else{
            throw new IllegalArgumentException("Course can not be enrolled");
        }
    };
    void drop(Course course) {
        if(course != null &&  isEnrolled(course.getId())){
            enrolledCourses.remove(course);
        }else{
            throw new IllegalArgumentException("Course can not be dropped");
        }
    };

    boolean isEnrolled(int courseId) {
        for (Course course : enrolledCourses) {
            if (course.getId() == courseId) {
                return true;
            }
        }
        return false;
    }
    public int getId() {
        return id;
    }
    boolean canEnrollMore() {
        return enrolledCourses != null && enrolledCourses.size() < 10;
    }
    public ArrayList<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
