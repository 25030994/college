/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.college;

/**
 *
 * @author Cossy
 */
 
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    String email;
    String course;

    public Student(int id, String name, int age, String email, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.course = course;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + 
               ", Email: " + email + ", Course: " + course;
    }
}

public class StudentManagementApp {

     public static ArrayList<Student> students = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayMainMenu();
    }

    public static void displayMainMenu() {
        System.out.println("STUDENT MANAGEMENT APPLICATION");
                System.out.println("*******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");

        String input = scanner.nextLine();
        if (input.equals("1")) {
            showMenu();
        } else {
            System.exit(0);
        }
    }

    public static void showMenu() {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new student.");
        System.out.println("(2) Search for a student.");
        System.out.println("(3) Delete a student.");
        System.out.println("(4) Print student report.");
        System.out.println("(5) Exit Application.");

        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> captureNewStudent();
            case "2" -> searchStudent();
            case "3" -> deleteStudent();
            case "4" -> printStudentReport();
            case "5" -> System.exit(0);
            default -> {
                System.out.println("Invalid choice. Please try again.");
                showMenu();
            }
        }
    }

    public static void captureNewStudent() {
        System.out.println("CAPTURE A NEW STUDENT");
        System.out.println("*******************************");

        System.out.print("Enter the student id: ");
        int id = getValidNumberInput("id");

        System.out.print("Enter the student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the student age: ");
        int age = getValidAge();

        System.out.print("Enter the student email: ");
        String email = scanner.nextLine();

        System.out.print("Enter the student course: ");
        String course = scanner.nextLine();

        students.add(new Student(id, name, age, email, course));

        System.out.println("Student details have been successfully saved!");
        returnToMenu();
    }

    public static int getValidAge() {
        while (true) {
            String input = scanner.nextLine();
            try {
                int age = Integer.parseInt(input);
                if (age >= 16) {
                    return age;
                } else {
                    System.out.println("You have entered an incorrect student age!!!");
                    System.out.print("Please re-enter the student age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect student age!!!");
                System.out.print("Please re-enter the student age >> ");
            }
        }
    }

    public static int getValidNumberInput(String field) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid " + field + ". Please enter a valid number: ");
            }
        }
    }

    public static void searchStudent() {
        System.out.println("SEARCH FOR A STUDENT");
        System.out.println("*******************************");
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            returnToMenu();
            return;
        }

        System.out.print("Enter student ID to search: ");
        int searchId = getValidNumberInput("ID");

        boolean found = false;
        for (Student student : students) {
            if (student.getId() == searchId) {
                System.out.println("Student found:");
                System.out.println(student);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with ID " + searchId + " not found.");
        }

        returnToMenu();
    }

    public static void deleteStudent() {
        System.out.println("DELETE A STUDENT");
        System.out.println("*******************************");
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            returnToMenu();
            return;
        }

        System.out.print("Enter student ID to delete: ");
        int deleteId = getValidNumberInput("ID");

        boolean removed = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == deleteId) {
                students.remove(i);
                System.out.println("Student with ID " + deleteId + " was deleted.");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("Student with ID " + deleteId + " not found.");
        }

        returnToMenu();
    }

    public static void printStudentReport() {
        System.out.println("STUDENT REPORT");
        System.out.println("*******************************");
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            System.out.println("Total students: " + students.size());
            System.out.println("----------------------------------");
            for (Student student : students) {
                System.out.println(student);
                System.out.println("----------------------------------");
            }
        }

        returnToMenu();
    }

    public static void returnToMenu() {
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        if (input.equals("1")) {
            showMenu();
        } else {
            System.exit(0);
        }
    }
}
