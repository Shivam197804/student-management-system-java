package daoimpl;

import dao.StudentDAO;
import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDAOImpl.java - Implementation of StudentDAO
 *
 * This is where ALL the actual database work happens.
 * Every method:
 *   1. Gets a connection
 *   2. Creates a PreparedStatement (safe, no SQL injection)
 *   3. Sets parameters
 *   4. Executes the query
 *   5. Closes resources in finally block
 *
 * PreparedStatement vs Statement:
 *   Statement:         "SELECT * FROM students WHERE id = " + id  ← UNSAFE (SQL injection risk)
 *   PreparedStatement: "SELECT * FROM students WHERE id = ?"      ← SAFE ✅
 */
public class StudentDAOImpl implements StudentDAO {

    // ─── 1. ADD STUDENT ──────────────────────────────────────────────────────
    @Override
    public boolean addStudent(Student student) {
        // ? = placeholder for values we'll set safely
        String sql = "INSERT INTO students (name, email, phone, marks, course) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            // Set each ? in order (1-indexed)
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setDouble(4, student.getMarks());
            ps.setString(5, student.getCourse());

            int rowsAffected = ps.executeUpdate(); // Returns number of rows inserted
            return rowsAffected > 0;               // true if at least 1 row was inserted

        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                System.out.println("❌ Error: Email already exists! Use a different email.");
            } else {
                System.out.println("❌ Error adding student: " + e.getMessage());
            }
            return false;

        } finally {
            // ALWAYS close resources to avoid memory leaks
            closeStatement(ps);
        }
    }

    // ─── 2. GET ALL STUDENTS ─────────────────────────────────────────────────
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>(); // Using Collections (ArrayList)
        String sql = "SELECT * FROM students";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery(); // Returns a ResultSet (like a table of results)

            // Loop through each row in the result
            while (rs.next()) {
                Student s = mapRowToStudent(rs); // Helper method (see bottom)
                students.add(s);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching students: " + e.getMessage());

        } finally {
            closeResources(ps, rs); // Close both statement and result set
        }

        return students;
    }

    // ─── 3. GET STUDENT BY ID ────────────────────────────────────────────────
    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id); // Set the ID parameter
            rs = ps.executeQuery();

            if (rs.next()) {           // If a row was found
                return mapRowToStudent(rs);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error searching by ID: " + e.getMessage());

        } finally {
            closeResources(ps, rs);
        }

        return null; // Return null if not found
    }

    // ─── 4. SEARCH BY NAME ───────────────────────────────────────────────────
    @Override
    public List<Student> searchByName(String name) {
        List<Student> students = new ArrayList<>();
        // LIKE '%?%' does partial matching (e.g., "am" matches "Amit", "Sham")
        String sql = "SELECT * FROM students WHERE name LIKE ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%"); // Wrap name with % for partial match
            rs = ps.executeQuery();

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error searching by name: " + e.getMessage());

        } finally {
            closeResources(ps, rs);
        }

        return students;
    }

    // ─── 5. UPDATE STUDENT ───────────────────────────────────────────────────
    @Override
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, email=?, phone=?, marks=?, course=? WHERE id=?";
        PreparedStatement ps = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setDouble(4, student.getMarks());
            ps.setString(5, student.getCourse());
            ps.setInt(6, student.getId());  // WHERE clause - match by ID

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error updating student: " + e.getMessage());
            return false;

        } finally {
            closeStatement(ps);
        }
    }

    // ─── 6. DELETE STUDENT ───────────────────────────────────────────────────
    @Override
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        PreparedStatement ps = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error deleting student: " + e.getMessage());
            return false;

        } finally {
            closeStatement(ps);
        }
    }

    // ─── 7. SORT BY MARKS ────────────────────────────────────────────────────
    @Override
    public List<Student> getStudentsSortedByMarks() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY marks DESC"; // DESC = highest first
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error sorting students: " + e.getMessage());

        } finally {
            closeResources(ps, rs);
        }

        return students;
    }

    // ─── 8. COUNT STUDENTS ───────────────────────────────────────────────────
    @Override
    public int getTotalStudentCount() {
        String sql = "SELECT COUNT(*) FROM students"; // COUNT(*) returns total rows
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1); // Column index 1 = the count value
            }

        } catch (SQLException e) {
            System.out.println("❌ Error counting students: " + e.getMessage());

        } finally {
            closeResources(ps, rs);
        }

        return 0;
    }

    // ─── 9. ADMIN LOGIN ──────────────────────────────────────────────────────
    @Override
    public boolean adminLogin(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Connection con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();

            return rs.next(); // true if a matching admin record exists

        } catch (SQLException e) {
            System.out.println("❌ Login error: " + e.getMessage());
            return false;

        } finally {
            closeResources(ps, rs);
        }
    }

    // ─── HELPER: Map a DB row → Student object ───────────────────────────────
    // Reads column values from current ResultSet row and creates a Student
    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getDouble("marks"),
            rs.getString("course")
        );
    }

    // ─── HELPER: Close PreparedStatement safely ──────────────────────────────
    private void closeStatement(PreparedStatement ps) {
        try {
            if (ps != null) ps.close();
        } catch (SQLException e) {
            System.out.println("Warning: Could not close statement.");
        }
    }

    // ─── HELPER: Close PreparedStatement + ResultSet safely ─────────────────
    private void closeResources(PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (SQLException e) {
            System.out.println("Warning: Could not close resources.");
        }
    }
}
