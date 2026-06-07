

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class DatabaseConnection {
   
    // Database credentials as constants [cite: 437]
    private static final String URL = "jdbc:mysql://localhost:3306/oop_lab_08"; // [cite: 444]
    private static final String USERNAME = "root"; // [cite: 241, 439]
    private static final String PASSWORD = ""; // Empty password for local insecure init [cite: 31, 242, 440]

    // Static method returning a Connection object [cite: 441, 442]
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

