package org.example;

import org.example.model.Course;
import org.example.model.Student;
import org.example.service.UniversityService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UniversityService universityService = new UniversityService();

        while (true) {
            printMenu();

            int choice = readInt(sc, "");

            if (choice < 1 || choice > 8) {
                System.out.println("Invalid choice");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        int id = readInt(sc, "Enter Student ID: ");
                        String name = readNonEmptyLine(sc, "Enter Student Name: ");
                        String email = readNonEmptyLine(sc, "Enter Student Email: ");
                        try {
                            universityService.addStudent(id, name, email);
                            System.out.println("Student added successfully");
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 2:
                        int courseID = readInt(sc, "Enter Course ID: ");
                        String courseTitle = readNonEmptyLine(sc, "Enter Course Title: ");
                        int maxSeats = readInt(sc, "Enter Course Maximum Seats: ");
                        try {
                            universityService.addCourse(courseID, courseTitle, maxSeats);
                            System.out.println("Course added successfully");
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 3:
                        int studentId = readInt(sc, "Enter Student ID: ");
                        int courseId = readInt(sc, "Enter Course ID: ");
                        try {
                            universityService.enrollStudent(studentId, courseId);
                            System.out.println("Enrollment successful");
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 4:
                        int stId = readInt(sc, "Enter Student ID: ");
                        int cId = readInt(sc, "Enter Course ID: ");
                        try {
                            universityService.dropStudent(stId, cId);
                            System.out.println("Dropped Successfully");
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 5:
                        try {
                            for (Student s : universityService.getAllStudents()) {
                                System.out.println(s);
                            }
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }

                        break;

                    case 6:
                       try {
                            for (Course c : universityService.getAllCourses()) {
                                System.out.println(c);
                            }
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }

                        break;

                    case 7:
                        int stuId = readInt(sc, "Enter Student ID: ");
                        try {
                            for (Course c : universityService.getStudentCourses(stuId)) {
                                System.out.println(c.getTitle());
                            }
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 8:
                        System.out.println("Exiting");
                        return;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 Add student");
        System.out.println("2 Add course");
        System.out.println("3 Enroll student");
        System.out.println("4 Drop student");
        System.out.println("5 List students");
        System.out.println("6 List courses");
        System.out.println("7 List enrolled courses");
        System.out.println("8 Exit");
        System.out.print("Choose: ");
    }

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            if (prompt != null && !prompt.isBlank()) {
                System.out.print(prompt);
            }
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number");
            }
        }
    }

    static String readNonEmptyLine(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty");
        }
    }
}
