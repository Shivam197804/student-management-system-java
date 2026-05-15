package main;

import service.StudentService;
import util.DBConnection;

import java.util.Scanner;

/**
 * Main.java - Application Entry Point
 *
 * This is the console menu dashboard (Bonus Feature ✅).
 * It handles all user interaction and delegates work to StudentService.
 *
 * HOW TO RUN:
 *   1. Compile all files
 *   2. Run this class: java main.Main
 *
 * Default Admin Login → username: admin | password: admin123
 */
public class Main {

    static Scanner sc      = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void main(String[] args) {

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   STUDENT MANAGEMENT SYSTEM (Java JDBC)  ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // ── Step 1: Admin Login ───────────────────────────────────────────────
        if (!adminLogin()) {
            System.out.println("❌ Too many failed attempts. Exiting.");
            DBConnection.closeConnection();
            return;
        }

        // ── Step 2: Show Main Menu ────────────────────────────────────────────
        boolean running = true;

        while (running) {
            printMenu();

            System.out.print("Enter your choice: ");
            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1  -> addStudent();
                case 2  -> service.displayAllStudents();
                case 3  -> searchById();
                case 4  -> searchByName();
                case 5  -> updateStudent();
                case 6  -> deleteStudent();
                case 7  -> service.displaySortedByMarks();
                case 8  -> service.displayStudentCount();
                case 0  -> {
                    running = false;
                    System.out.println("\n👋 Thank you for using Student Management System. Goodbye!");
                }
                default -> System.out.println("⚠️  Invalid choice! Please select from the menu.");
            }
        }

        // Close DB connection when program exits
        DBConnection.closeConnection();
        sc.close();
    }

    // ─── ADMIN LOGIN ─────────────────────────────────────────────────────────
    static boolean adminLogin() {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("\n🔑 Enter username: ");
            String username = sc.nextLine().trim();

            System.out.print("🔑 Enter password: ");
            String password = sc.nextLine().trim();

            if (service.login(username, password)) {
                System.out.println("\n✅ Login successful! Welcome, " + username + "!");
                return true;
            } else {
                attempts++;
                System.out.println("❌ Invalid credentials. Attempts left: " + (3 - attempts));
            }
        }
        return false;
    }

    // ─── MENU ────────────────────────────────────────────────────────────────
    static void printMenu() {
        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│         📚 MAIN MENU                │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│  1. ➕ Add Student                  │");
        System.out.println("│  2. 📋 View All Students            │");
        System.out.println("│  3. 🔍 Search by ID                 │");
        System.out.println("│  4. 🔎 Search by Name               │");
        System.out.println("│  5. ✏️  Update Student               │");
        System.out.println("│  6. 🗑️  Delete Student               │");
        System.out.println("│  7. 📊 Sort by Marks                │");
        System.out.println("│  8. 🔢 Count Students               │");
        System.out.println("│  0. 🚪 Exit                         │");
        System.out.println("└─────────────────────────────────────┘");
    }

    // ─── OPTION 1: ADD STUDENT ───────────────────────────────────────────────
    static void addStudent() {
        System.out.println("\n── Add New Student ──────────────────────");

        System.out.print("Name   : ");
        String name = sc.nextLine().trim();

        System.out.print("Email  : ");
        String email = sc.nextLine().trim();

        System.out.print("Phone  : ");
        String phone = sc.nextLine().trim();

        System.out.print("Marks  : ");
        double marks;
        try {
            marks = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid marks input. Please enter a number.");
            return;
        }

        System.out.print("Course : ");
        String course = sc.nextLine().trim();

        service.addStudent(name, email, phone, marks, course);
    }

    // ─── OPTION 3: SEARCH BY ID ──────────────────────────────────────────────
    static void searchById() {
        System.out.print("\nEnter Student ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            service.searchById(id);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid ID. Please enter a number.");
        }
    }

    // ─── OPTION 4: SEARCH BY NAME ────────────────────────────────────────────
    static void searchByName() {
        System.out.print("\nEnter name (or part of name) to search: ");
        String name = sc.nextLine().trim();
        service.searchByName(name);
    }

    // ─── OPTION 5: UPDATE STUDENT ────────────────────────────────────────────
    static void updateStudent() {
        System.out.println("\n── Update Student ───────────────────────");
        System.out.print("Enter Student ID to update: ");

        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid ID.");
            return;
        }

        System.out.print("New Name   : ");
        String name = sc.nextLine().trim();

        System.out.print("New Email  : ");
        String email = sc.nextLine().trim();

        System.out.print("New Phone  : ");
        String phone = sc.nextLine().trim();

        System.out.print("New Marks  : ");
        double marks;
        try {
            marks = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid marks.");
            return;
        }

        System.out.print("New Course : ");
        String course = sc.nextLine().trim();

        service.updateStudent(id, name, email, phone, marks, course);
    }

    // ─── OPTION 6: DELETE STUDENT ────────────────────────────────────────────
    static void deleteStudent() {
        System.out.print("\nEnter Student ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());

            // Ask for confirmation before deleting
            System.out.print("⚠️  Are you sure you want to delete ID " + id + "? (yes/no): ");
            String confirm = sc.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                service.deleteStudent(id);
            } else {
                System.out.println("❎ Delete cancelled.");
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid ID.");
        }
    }
}
