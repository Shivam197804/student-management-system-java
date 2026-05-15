package service;

import dao.StudentDAO;
import daoimpl.StudentDAOImpl;
import model.Student;

import java.util.List;

/**
 * StudentService.java - Service / Business Logic Layer
 *
 * WHY DO WE NEED A SERVICE LAYER?
 * The DAO layer only does DB operations.
 * The Service layer handles:
 *   - Input validation BEFORE hitting the DB
 *   - Business rules (e.g., marks must be 0–100)
 *   - Keeps Main.java clean (no messy logic there)
 *
 * LAYER ARCHITECTURE (Real-world pattern):
 *   Main.java → StudentService → StudentDAOImpl → MySQL
 */
public class StudentService {

    // Service uses the DAO interface type (not the implementation)
    // This is called "Programming to Interface" - a best practice
    private StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAOImpl();
    }

    // ─── ADD STUDENT (with validation) ───────────────────────────────────────
    public boolean addStudent(String name, String email, String phone, double marks, String course) {

        // Validate: name and email cannot be empty
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Validation Error: Name cannot be empty!");
            return false;
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            System.out.println("❌ Validation Error: Invalid email address!");
            return false;
        }
        // Validate: marks must be between 0 and 100
        if (marks < 0 || marks > 100) {
            System.out.println("❌ Validation Error: Marks must be between 0 and 100!");
            return false;
        }

        // All valid – create Student object and send to DAO
        Student student = new Student(name.trim(), email.trim(), phone.trim(), marks, course.trim());
        boolean result = studentDAO.addStudent(student);

        if (result) System.out.println("✅ Student added successfully!");
        return result;
    }

    // ─── VIEW ALL STUDENTS ───────────────────────────────────────────────────
    public void displayAllStudents() {
        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("⚠️  No students found in the database.");
            return;
        }

        printTableHeader();
        for (Student s : students) {
            System.out.println(s); // Uses Student.toString()
        }
        printTableFooter();
        System.out.println("Total: " + students.size() + " student(s)");
    }

    // ─── SEARCH BY ID ────────────────────────────────────────────────────────
    public void searchById(int id) {
        if (id <= 0) {
            System.out.println("❌ ID must be a positive number!");
            return;
        }

        Student s = studentDAO.getStudentById(id);

        if (s != null) {
            printTableHeader();
            System.out.println(s);
            printTableFooter();
        } else {
            System.out.println("⚠️  No student found with ID: " + id);
        }
    }

    // ─── SEARCH BY NAME ──────────────────────────────────────────────────────
    public void searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Please enter a name to search!");
            return;
        }

        List<Student> results = studentDAO.searchByName(name.trim());

        if (results.isEmpty()) {
            System.out.println("⚠️  No student found with name containing: " + name);
        } else {
            printTableHeader();
            for (Student s : results) System.out.println(s);
            printTableFooter();
            System.out.println("Found: " + results.size() + " student(s)");
        }
    }

    // ─── UPDATE STUDENT ──────────────────────────────────────────────────────
    public boolean updateStudent(int id, String name, String email, String phone, double marks, String course) {
        if (marks < 0 || marks > 100) {
            System.out.println("❌ Validation Error: Marks must be between 0 and 100!");
            return false;
        }

        Student s = new Student(id, name.trim(), email.trim(), phone.trim(), marks, course.trim());
        boolean result = studentDAO.updateStudent(s);

        if (result) System.out.println("✅ Student updated successfully!");
        else        System.out.println("⚠️  Student with ID " + id + " not found.");

        return result;
    }

    // ─── DELETE STUDENT ──────────────────────────────────────────────────────
    public boolean deleteStudent(int id) {
        boolean result = studentDAO.deleteStudent(id);

        if (result) System.out.println("✅ Student with ID " + id + " deleted.");
        else        System.out.println("⚠️  Student with ID " + id + " not found.");

        return result;
    }

    // ─── SORT BY MARKS ───────────────────────────────────────────────────────
    public void displaySortedByMarks() {
        List<Student> students = studentDAO.getStudentsSortedByMarks();

        if (students.isEmpty()) {
            System.out.println("⚠️  No students found.");
            return;
        }

        System.out.println("\n📊 Students Ranked by Marks (Highest First):");
        printTableHeader();
        int rank = 1;
        for (Student s : students) {
            System.out.printf("Rank #%d  ", rank++);
            System.out.println(s);
        }
        printTableFooter();
    }

    // ─── COUNT STUDENTS ──────────────────────────────────────────────────────
    public void displayStudentCount() {
        int count = studentDAO.getTotalStudentCount();
        System.out.println("\n📦 Total number of students in database: " + count);
    }

    // ─── ADMIN LOGIN ─────────────────────────────────────────────────────────
    public boolean login(String username, String password) {
        return studentDAO.adminLogin(username, password);
    }

    // ─── TABLE PRINT HELPERS ─────────────────────────────────────────────────
    private void printTableHeader() {
        System.out.println("\n" + "─".repeat(102));
        System.out.printf("| %-4s | %-20s | %-25s | %-12s | %-6s | %-20s |%n",
                "ID", "Name", "Email", "Phone", "Marks", "Course");
        System.out.println("─".repeat(102));
    }

    private void printTableFooter() {
        System.out.println("─".repeat(102));
    }
}
