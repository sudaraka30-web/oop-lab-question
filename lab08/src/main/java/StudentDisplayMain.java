/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentDisplayMain {
 

 // [cite: 511]
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO(); // [cite: 513]
        
        // Before running, execute the batch sample SQL in your MySQL Client window to populate tables [cite: 494, 497]
        System.out.println("--- Displaying All Current Student Records ---");
        studentDAO.displayAllStudents(); // [cite: 514]
    }
}

