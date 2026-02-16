package org.example;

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
                        universityService.addStudent(id, name, email);
                        break;

                    case 2:
                        int courseID = readInt(sc, "Enter Course ID: ");
                        String courseTitle = readNonEmptyLine(sc, "Enter Course Title: ");
                        int maxSeats = readInt(sc, "Enter Course Maximum Seats: ");
                        universityService.addCourse(courseID, courseTitle, maxSeats);
                        break;

                    case 3:
                        int studentId = readInt(sc, "Enter Student ID: ");
                        int courseId = readInt(sc, "Enter Course ID: ");
                        universityService.enrollStudent(studentId, courseId);
                        break;

                    case 4:
                        int stId = readInt(sc, "Enter Student ID: ");
                        int cId = readInt(sc, "Enter Course ID: ");
                        universityService.dropStudent(stId, cId);
                        break;

                    case 5:
                        for (Student s : universityService.getAllStudents()) {
                            System.out.println(s.toString());
                        }
                        break;

                    case 6:
                        for (Course c : universityService.getAllCourses()) {
                            System.out.println(c.toString());
                        }
                        break;

                    case 7:
                        int stuId = readInt(sc, "Enter Student ID: ");
                        for (Course c : universityService.getStudentCourses(stuId)) {
                            System.out.println(c.getTitle());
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
