package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconn {

    private static final String URL = "jdbc:mysql://localhost:3306/etts?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection attemptConnection() {
        Connection con = null;
        try {
            // Load MySQL JDBC Driver (optional in newer versions, but safe to include)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish the connection
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database connected successfully!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found. Add MySQL Connector/J to project libraries.");
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
        }

        return con;
    }

    public static void main(String[] args) {
        // Test connection
        Connection testCon = attemptConnection();
        if (testCon != null) {
            try {
                testCon.close();
                System.out.println("Connection test completed and closed.");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}