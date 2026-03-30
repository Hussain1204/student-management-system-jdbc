package com.student.main;

import com.student.dao.StudentDAO;
import com.student.dao.StudentDAOImpl;
import com.student.db.DBConnection;
import com.student.model.Student;
import com.student.service.AdminService;
import com.student.service.StudentService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Console menu entry point.
 */
public class Main {

    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection();
             Scanner scanner = new Scanner(System.in)) {

            StudentDAO studentDAO = new StudentDAOImpl(connection);
            StudentService studentService = new StudentService(studentDAO);
            AdminService adminService = new AdminService();

            if (!handleLogin(scanner, adminService)) {
                System.out.println("Too many failed attempts. Exiting application.");
                return;
            }

            runMenu(scanner, studentService);
        } catch (SQLException exception) {
            System.out.println("Database error occurred: " + exception.getMessage());
        }
    }

    private static boolean handleLogin(Scanner scanner, AdminService adminService) {
        System.out.println("========== Admin Login ==========");

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();

            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            if (adminService.login(username, password)) {
                System.out.println("Login successful. Welcome, Admin!\n");
                return true;
            }

            System.out.println("Invalid credentials. Attempts left: " + (3 - attempt));
        }

        return false;
    }

    private static void runMenu(Scanner scanner, StudentService studentService) {
        while (true) {
            printMenu();
            int choice = readInt(scanner, "Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> addStudent(scanner, studentService);
                    case 2 -> viewStudents(scanner, studentService);
                    case 3 -> searchStudent(scanner, studentService);
                    case 4 -> updateStudent(scanner, studentService);
                    case 5 -> deleteStudent(scanner, studentService);
                    case 6 -> showReport(studentService);
                    case 7 -> {
                        System.out.println("Thank you for using Smart Student Management System.");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please select from menu.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Validation error: " + exception.getMessage());
            } catch (SQLException exception) {
                System.out.println("Database error: " + exception.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========== Smart Student Management ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students (with sort + pagination)");
        System.out.println("3. Search Student (by ID / Name)");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student");
        System.out.println("6. Generate Report (Average Marks)");
        System.out.println("7. Exit");
    }

    private static void addStudent(Scanner scanner, StudentService studentService) throws SQLException {
        System.out.println("\n--- Add Student ---");
        String name = readNonEmptyString(scanner, "Enter name: ");
        String email = readNonEmptyString(scanner, "Enter email: ");
        String course = readNonEmptyString(scanner, "Enter course: ");
        double marks = readDouble(scanner, "Enter marks (0-100): ");

        Student student = new Student(name, email, course, marks);
        boolean saved = studentService.addStudent(student);

        if (saved) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Student could not be added.");
        }
    }

    private static void viewStudents(Scanner scanner, StudentService studentService) throws SQLException {
        System.out.println("\n--- View Students ---");
        int limit = readInt(scanner, "Enter page size (e.g., 5): ");
        int page = readInt(scanner, "Enter page number (starting from 1): ");
        String sortBy = readNonEmptyString(scanner, "Sort by (name/marks): ");

        int offset = (page - 1) * limit;
        List<Student> students = studentService.getAllStudents(limit, offset, sortBy);

        if (students.isEmpty()) {
            System.out.println("No students found for this page.");
            return;
        }

        students.forEach(System.out::println);
    }

    private static void searchStudent(Scanner scanner, StudentService studentService) throws SQLException {
        System.out.println("\n--- Search Student ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        int choice = readInt(scanner, "Enter choice: ");

        if (choice == 1) {
            int id = readInt(scanner, "Enter student ID: ");
            Student student = studentService.getStudentById(id);
            if (student == null) {
                System.out.println("Student not found.");
            } else {
                System.out.println(student);
            }
        } else if (choice == 2) {
            String name = readNonEmptyString(scanner, "Enter name to search: ");
            List<Student> students = studentService.searchStudentsByName(name);
            if (students.isEmpty()) {
                System.out.println("No matching students found.");
            } else {
                students.forEach(System.out::println);
            }
        } else {
            System.out.println("Invalid search option.");
        }
    }

    private static void updateStudent(Scanner scanner, StudentService studentService) throws SQLException {
        System.out.println("\n--- Update Student ---");
        int id = readInt(scanner, "Enter student ID to update: ");

        Student existingStudent = studentService.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readNonEmptyString(scanner, "Enter new name: ");
        String email = readNonEmptyString(scanner, "Enter new email: ");
        String course = readNonEmptyString(scanner, "Enter new course: ");
        double marks = readDouble(scanner, "Enter new marks (0-100): ");

        Student updatedStudent = new Student(id, name, email, course, marks);
        boolean updated = studentService.updateStudent(updatedStudent);

        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void deleteStudent(Scanner scanner, StudentService studentService) throws SQLException {
        System.out.println("\n--- Delete Student ---");
        int id = readInt(scanner, "Enter student ID to delete: ");

        boolean deleted = studentService.deleteStudent(id);

        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("No student found with given ID.");
        }
    }

    private static void showReport(StudentService studentService) throws SQLException {
        System.out.println("\n--- Student Report ---");
        int totalStudents = studentService.getStudentCount();
        double averageMarks = studentService.getAverageMarks();

        System.out.println("Total Students: " + totalStudents);
        System.out.printf("Average Marks: %.2f%n", averageMarks);
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid decimal number.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Field cannot be empty.");
        }
    }
}
