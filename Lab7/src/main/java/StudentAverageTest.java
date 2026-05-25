/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentAverageTest {
  
    public static void main(String[] args) {
        // Create one object with 0 as the number of students
        StudentAverageCalculator calculator = new StudentAverageCalculator(500, 0);

        try {
            // Attempt risky code inside the try block
            int average = calculator.calculateAverage();
            System.out.println("Average: " + average);
        } 
        catch (ArithmeticException e) {
            // Part B: Catch the exception and print error message
            System.out.println("Error: Number of students cannot be zero.");
        } 
        finally {
            // Finally block always runs for cleanup or completion messages
            System.out.println("Average calculation completed.");
        }

        // Program continues after try-catch-finally
        System.out.println("Program continues...");
    }

    
}
