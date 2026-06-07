/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class StudentConnectionTest {
  





    public static void main(String[] args) {
        try {
            // Attempt a local connection instance call [cite: 448]
          DatabaseConnection.getConnection();
            System.out.println("Database connected successfully."); // [cite: 450]
        } catch (SQLException e) { // [cite: 451]
            System.out.println("Database connection failed: " + e.getMessage()); // [cite: 452]
        }
    }
}

