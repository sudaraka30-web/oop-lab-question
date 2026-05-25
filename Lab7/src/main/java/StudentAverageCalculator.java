/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentAverageCalculator {
 
    // Part A: Private attributes
    private int totalMarks;
    private int numberOfStudents;

    // Constructor to initialize values
    public StudentAverageCalculator(int totalMarks, int numberOfStudents) {
        this.totalMarks = totalMarks;
        this.numberOfStudents = numberOfStudents;
    }

    // Method to calculate average (does not handle exception internally)
    public int calculateAverage() {
        return totalMarks / numberOfStudents;
    }

    
}
