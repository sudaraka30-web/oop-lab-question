/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class StudentDAO {






    // --- QUESTION 2: INSERT METHOD ---
    public void addStudent(Student student) { // [cite: 476]
        String sql = "INSERT INTO students (student_id, student_name, mark) VALUES (?, ?, ?)"; // [cite: 480, 481]
        
        try (Connection connection = DatabaseConnection.getConnection(); // [cite: 478]
             PreparedStatement statement = connection.prepareStatement(sql)) { // [cite: 479]
            
            // Setting placeholder values safely [cite: 416]
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getStudentName());
            statement.setInt(3, student.getMark());
            
            statement.executeUpdate(); // Running insert operation [cite: 303, 482]
            System.out.println("Student added successfully."); // [cite: 484]
            
        } catch (SQLException e) { // [cite: 426]
            System.out.println("Database error: " + e.getMessage()); // [cite: 452]
        }
    }

    // --- QUESTION 3: DISPLAY ALL METHOD ---
    public void displayAllStudents() { // [cite: 503]
        String sql = "SELECT student_id, student_name, mark FROM students"; // [cite: 506]
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) { // Running select query [cite: 303, 507, 508]
            
            // Loop through results and print each student record clearly [cite: 386, 509]
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("student_id") + 
                                   " | Name: " + resultSet.getString("student_name") + 
                                   " | Mark: " + resultSet.getInt("mark"));
            }
            
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // --- QUESTION 4: PART A (SEARCH BY ID METHOD) ---
    public void findStudentById(int studentId) { // [cite: 522]
        String sql = "SELECT student_id, student_name, mark FROM students WHERE student_id = ?"; // [cite: 526]
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) { // [cite: 524]
            
            statement.setInt(1, studentId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) { // Record found [cite: 531, 532]
                    System.out.println("Found -> ID: " + resultSet.getInt("student_id") + 
                                       " | Name: " + resultSet.getString("student_name") + 
                                       " | Mark: " + resultSet.getInt("mark"));
                } else { // Record not found [cite: 533, 535]
                    System.out.println("Student not found."); // [cite: 529]
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // --- QUESTION 4: PART B (UPDATE MARK METHOD) ---
    public void updateStudentMark(int studentId, int newMark) { // [cite: 538]
        String sql = "UPDATE students SET mark = ? WHERE student_id = ?"; // [cite: 542]
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) { // [cite: 540]
            
            statement.setInt(1, newMark);
            statement.setInt(2, studentId);
            
            int rowsUpdated = statement.executeUpdate(); // [cite: 543, 549]
            if (rowsUpdated > 0) { // Check if a row was actually changed [cite: 544]
                System.out.println("Student mark updated successfully."); // [cite: 545]
            } else { // No row matched the specified ID [cite: 546]
                System.out.println("Student not found. Mark not updated."); // [cite: 547]
            }
            
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
    

