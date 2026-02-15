package org.example;

import java.util.ArrayList;

public class UniversityService {
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    public Student addStudent(int id, String name, String email) throws Exception {
        if(id < 0) {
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
        return s;
    };

    public Course addCourse(int id, String title, int maxSeats) throws Exception {
        if(id < 0) {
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
        return c;
    };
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
            s.enroll(c);
            c.addStudent(s);
        } else {
            throw new IllegalArgumentException("Incorrect Student or Course ID");
        }
    }

    public void dropStudent(int studentId, int courseId){
        findStudentById(studentId).drop(findCourseById(courseId));
    };
    public ArrayList<Student> getAllStudents(){
        return null;
    };
    public ArrayList<Course> getAllCourses(){
        return null;
    };
    public ArrayList<Course> getStudentCourses(int studentId){
        if(findStudentById(studentId) != null) {
            return findStudentById(studentId).getEnrolledCourses();
        }
        return new ArrayList<>();
    }

    static boolean isValidEmail(String email) {
        return email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }

}
