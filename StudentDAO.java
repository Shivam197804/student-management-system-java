package dao;

import model.Student;
import java.util.List;

/**
 * StudentDAO.java - DAO Interface (Data Access Object)
 *
 * WHY USE AN INTERFACE?
 * - Defines a CONTRACT: "any class implementing this MUST have these methods"
 * - Separation of concerns: service layer doesn't care HOW data is fetched
 * - Easy to swap DB (MySQL → PostgreSQL) without changing other classes
 * - Makes unit testing easier (you can mock the DAO)
 *
 * This is a classic Design Pattern used in real projects!
 */
public interface StudentDAO {

    // Add a new student to the database
    boolean addStudent(Student student);

    // Get all students from the database
    List<Student> getAllStudents();

    // Find one student by their ID
    Student getStudentById(int id);

    // Search students by name (partial match supported)
    List<Student> searchByName(String name);

    // Update an existing student's details
    boolean updateStudent(Student student);

    // Delete a student by ID
    boolean deleteStudent(int id);

    // Get all students sorted by marks (highest first)
    List<Student> getStudentsSortedByMarks();

    // Count total number of students
    int getTotalStudentCount();

    // Admin login check
    boolean adminLogin(String username, String password);
}
