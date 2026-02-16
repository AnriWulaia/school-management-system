package org.example;

import java.util.ArrayList;

public class UniversityService {
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    public void addStudent(int id, String name, String email) throws Exception {
        if(id <= 0) {
            throw new Exception("Incorrect Student ID");
        }
        if(findStudentById(id) != null) {
            throw new Exception("Student id already exists");
        }
        if(!isValidEmail(email)) {
            throw new Exception("Email is not valid");
        }

        Student s = new Student(id, name, email);
        students.add(s);
        System.out.println("New student has been added successfully");
    }

    public void addCourse(int id, String title, int maxSeats) throws Exception {
        if(id <= 0) {
            throw new Exception("Incorrect Course ID");
        }
        if(findCourseById(id) != null) {
            throw new Exception("Course id already exists");
        }
        if(maxSeats < 1) {
            throw new IllegalArgumentException("Incorrect max number of seats");
        }
        Course c = new Course(id,title,maxSeats);
        courses.add(c);
        System.out.println("New course has been added successfully");
    }
    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    public Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id)
                return c;
        }
        return null;
    }
    public void enrollStudent(int studentId, int courseId) throws Exception {
        Student s = findStudentById(studentId);
        Course c = findCourseById(courseId);

        if (studentId > 0 && courseId > 0 && s != null && c != null) {
            c.addStudent(s);
            s.enroll(c);
            System.out.println("Course " + c.getId() + " is enrolled");
        } else {
            throw new IllegalArgumentException("Incorrect Student or Course ID");
        }
    }

    public void dropStudent(int studentId, int courseId){
        Student s = findStudentById(studentId);
        Course c = findCourseById(courseId);

        s.drop(c);
        c.removeStudent(s);
        System.out.println("Student with ID " + studentId + " has been dropped from course " + courseId);
    }
    public ArrayList<Student> getAllStudents(){
        return students;
    }
    public ArrayList<Course> getAllCourses(){
        return courses;
    }
    public ArrayList<Course> getStudentCourses(int studentId){
        Student st =  findStudentById(studentId);
        if(st != null) {
            return st.getEnrolledCourses();
        }
        return new ArrayList<>();
    }

    static boolean isValidEmail(String email) {
        return email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }

}
