package org.example.service;

import org.example.db.DbConnection;
import org.example.model.Course;
import org.example.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UniversityService {

    public void addStudent(int id, String name, String email) throws Exception {

        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (email == null || email.isBlank() || !isValidEmail(email)) {
            throw new IllegalArgumentException("Email is not valid");
        }

        String sql = "insert into students (id, name, email) values (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);

            ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getMessage().contains("students_pkey")) {
                throw new Exception("Student with this ID already exists");
            }
            if (e.getMessage().contains("email")) {
                throw new Exception("Email already exists");
            }
            throw e;
        }
    }

    public void addCourse(int id, String title, int maxSeats) throws Exception {
        if(id <= 0) {
            throw new IllegalArgumentException("Course ID must be positive");
        }
        if(maxSeats < 1) {
            throw new IllegalArgumentException("Incorrect max number of seats");
        }

        String sql = "insert into courses (id, title, maxSeats) values (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, title);
            ps.setInt(3, maxSeats);

            ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getMessage().contains("courses_pkey")) {
                throw new Exception("Course with this ID already exists");
            }
            throw e;
        }
    }
    public Student findStudentById(int studentId) throws Exception {

        if (studentId <= 0) {
            return null;
        }

        String sql = " select id, name, email from students where id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                }
            }
        }

        return null;
    }

    public Course findCourseById(int courseId) throws Exception{
        if (courseId <= 0) {
            return null;
        }

        String sql = " select id, title, maxseats from courses where id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, courseId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Course(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getInt("maxseats")
                    );
                }
            }
        }

        return null;
    }

    public void enrollStudent(int studentId, int courseId) throws Exception {

        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Student ID and Course ID must be positive");
        }

        if (findStudentById(studentId) == null) {
            throw new IllegalArgumentException("Student not found");
        }
        if (findCourseById(courseId) == null) {
            throw new IllegalArgumentException("Course not found");
        }

        String sql = "insert into enrollments (studentid, courseid) values (?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();

        } catch (SQLException e) {
            if (e.getMessage().contains("enrollments_pkey")) {
                throw new Exception("Student is already enrolled in this course");
            }
            throw e;
        }
    }

    public void dropStudent(int studentId, int courseId) throws Exception {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Student ID and Course ID must be positive");
        }
        String sql = """
            delete from enrollments
            where studentid = ? and courseid = ?
            """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            int removedRows = ps.executeUpdate();

            if (removedRows == 0) {
                throw new IllegalArgumentException("Student is not enrolled in this course");
            }
        }
    }
    public List<Student> getAllStudents() throws Exception {
        String sql = "select id, name, email from students order by id";
        List<Student> students = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        }

        return students;
    }
    public List<Course> getAllCourses() throws Exception{
        String sql = "select id, title, maxseats from courses order by id";
        List<Course> courses = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                courses.add(new Course(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getInt("maxseats")
                ));
            }
        }

        return courses;
    }
    public List<Course> getStudentCourses(int studentId) throws Exception {
        Student st =  findStudentById(studentId);

        String sql = """ 
                select id, title from courses c
                join enrollments e
                on c.id = e.courseid where e.studentid = ?
                order by c.id""";

        List<Course> courses = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(new Course(
                            rs.getInt("id"),
                            rs.getString("title"),
                            0
                    ));
                }
            }
        }
        return courses;
    }

    static boolean isValidEmail(String email) {
        return email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }

}
