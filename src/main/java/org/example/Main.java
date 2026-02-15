package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UniversityService universityService = new UniversityService();
        while(true){
            printMenu();

            int choice = readInt(sc);

            if(choice < 1 || choice > 6){
                System.out.println("Invalid choice");
                continue;
            }

            try{
                switch (choice){
                    case 1:
                        System.out.println("Enter Student ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                        int id = sc.nextInt();
                        System.out.println("Enter Student Name: ");
                        String name = sc.next();
                        System.out.println("Enter Student Email: ");
                        String email = sc.next();
                        universityService.addStudent(id, name, email);
                        break;
                    case 2:
                        System.out.println("Enter Course ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                        int courseID = sc.nextInt();
                        System.out.println("Enter Course Title: ");
                        String courseTitle = sc.next();
                        System.out.println("Enter Course Maximum Seats: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                        int maxSeats = sc.nextInt();
                        universityService.addCourse(courseID, courseTitle, maxSeats);
                        break;
                    case 3:
                        System.out.println("Enter Student ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                        int studentId = sc.nextInt();
                        System.out.println("Enter Course ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                        int courseId = sc.nextInt();

                        universityService.enrollStudent(studentId, courseId);
                        break;
                    case 4:
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a number: ");
                            sc.next();
                        }
                    case 5:
                        for(Course c : universityService.getStudentCourses(1)){
                            System.out.println(c.getId());
                        }
                        break;
                }
            }catch(Exception e){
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
        System.out.println("7 Exit");
        System.out.print("Choose: ");
    }
    static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Enter a number:");
            sc.next();
        }
        return sc.nextInt();
    }

}

