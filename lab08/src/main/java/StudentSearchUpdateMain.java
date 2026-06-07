/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentSearchUpdateMain {
  
 

 // [cite: 551]
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO(); // [cite: 553]
        
        System.out.println("--- 1. Initial Search ---");
        studentDAO.findStudentById(1); // [cite: 554]
        
        System.out.println("\n--- 2. Modifying Mark Parameter ---");
        studentDAO.updateStudentMark(1, 95); // [cite: 555]
        
        System.out.println("\n--- 3. Verifying Updated Entry ---");
        studentDAO.findStudentById(1); // [cite: 556]
    }
}

