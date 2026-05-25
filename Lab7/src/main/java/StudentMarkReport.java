/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentMarkReport {
    
    // Part A: Private array attribute
    private String[] marks;

    // Constructor
    public StudentMarkReport(String[] marks) {
        this.marks = marks;
    }

    // Method to fetch and convert a mark from an index
    public int getMarkAt(int index) {
        String selectedMarkText = marks[index];
        return Integer.parseInt(selectedMarkText);
    }

    
}
