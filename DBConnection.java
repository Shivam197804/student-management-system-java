package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java - Database Utility Class
 * Provides a single reusable database connection (Singleton-like pattern).
 *
 * HOW JDBC CONNECTION WORKS:
 *   1. Load the MySQL JDBC Driver
 *   2. Provide URL, username, password
 *   3. DriverManager gives us a Connection object
 *   4. Use that Connection to run SQL queries
 */
public class DBConnection {

    // ── Connection settings ── Change these to match YOUR MySQL setup ─────────
    private static final String URL      = "jdbc:mysql://localhost:3306/student_db";
    private static final String USERNAME = "root";       // Your MySQL username
    private static final String PASSWORD = "root";       // Your MySQL password
    // ─────────────────────────────────────────────────────────────────────────

    // Static connection object (shared across all calls)
    private static Connection connection = null;

    /**
     * Returns the database connection.
     * Creates a new one only if it doesn't exist yet.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Step 1: Load MySQL JDBC Driver class into memory
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Step 2: Create connection using URL, user, password
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

                System.out.println("✅ Database connected successfully!");

            } catch (ClassNotFoundException e) {
                // This happens if mysql-connector.jar is NOT in the classpath
                System.out.println("❌ MySQL Driver not found! Add mysql-connector-java.jar to your project.");
                throw new SQLException("JDBC Driver missing: " + e.getMessage());
            }
        }
        return connection;
    }

    /**
     * Closes the database connection safely.
     * Call this when the program exits.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Database connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("Warning: Could not close connection - " + e.getMessage());
        }
    }
}
