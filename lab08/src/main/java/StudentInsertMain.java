/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentInsertMain {
   
   

 // [cite: 486]
    public static void main(String[] args) {
        // Create one Student object instance [cite: 488]
        Student sampleStudent = new Student(11, "Nimal Perera", 82); 
        
        // Setup DAO and call addStudent logic [cite: 489, 490]
        StudentDAO studentDAO = new StudentDAO();
        studentDAO.addStudent(sampleStudent);
    }
}

