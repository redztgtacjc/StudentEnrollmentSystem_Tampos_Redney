/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // URL pointing to your local MySQL server and your specific database
    private static final String URL = "jdbc:mysql://localhost:3306/EnrollmentSystem";
    private static final String USER = "root";       // Default XAMPP username
    private static final String PASSWORD = "April28";       // Default XAMPP password is empty

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish the live connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
        return conn;
    }
}