/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentMarkReportTest {
    
    public static void main(String[] args) {
        // Given initial array setup
        String[] marksData = {"78", "82", "absent", "90"};
        StudentMarkReport report = new StudentMarkReport(marksData);

        // --- Part B: Test an Invalid Array Index ---
        try {
            int mark = report.getMarkAt(6); // Index 6 does not exist
            System.out.println("Mark: " + mark);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Selected mark position does not exist.");
        } 
        finally {
            System.out.println("Array access checking completed.");
        }

        // --- Part C: Test an Invalid Number Format ---
        try {
            int mark = report.getMarkAt(2); // Index 2 contains "absent"
            System.out.println("Mark: " + mark);
        } 
        catch (NumberFormatException e) {
            System.out.println("Error: Selected mark is not a valid number.");
        } 
        finally {
            System.out.println("Number conversion checking completed.");
        }

        // Final output statement after both blocks
        System.out.println("Report checking completed.");
    }

}
