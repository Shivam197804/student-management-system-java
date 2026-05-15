package model;

/**
 * Student.java - Model class (Blueprint for a Student object)
 * This class represents a single student with all their details.
 * Uses OOP concepts: Encapsulation (private fields + getters/setters)
 */
public class Student {

    // Private fields - only accessible via getters/setters (Encapsulation)
    private int id;
    private String name;
    private String email;
    private String phone;
    private double marks;
    private String course;

    // ─── Constructors ────────────────────────────────────────────────────────

    // Empty constructor - used when creating a blank Student object
    public Student() {}

    // Constructor WITHOUT id - used when adding a new student (DB auto-generates ID)
    public Student(String name, String email, String phone, double marks, String course) {
        this.name   = name;
        this.email  = email;
        this.phone  = phone;
        this.marks  = marks;
        this.course = course;
    }

    // Constructor WITH id - used when fetching from database
    public Student(int id, String name, String email, String phone, double marks, String course) {
        this.id     = id;
        this.name   = name;
        this.email  = email;
        this.phone  = phone;
        this.marks  = marks;
        this.course = course;
    }

    // ─── Getters and Setters ─────────────────────────────────────────────────

    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getName()          { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail()               { return email; }
    public void setEmail(String email)     { this.email = email; }

    public String getPhone()               { return phone; }
    public void setPhone(String phone)     { this.phone = phone; }

    public double getMarks()               { return marks; }
    public void setMarks(double marks)     { this.marks = marks; }

    public String getCourse()              { return course; }
    public void setCourse(String course)   { this.course = course; }

    // ─── toString (for printing student details neatly) ──────────────────────
    @Override
    public String toString() {
        return String.format(
            "| %-4d | %-20s | %-25s | %-12s | %-6.1f | %-20s |",
            id, name, email, phone, marks, course
        );
    }
}
