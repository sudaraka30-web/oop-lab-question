/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab08;

/**
 *
 * @author HP
 */
public class Lab08 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    /**
     *
     * @author HP
     */
    public static class StudentDAO {
    }

    /**
     *
     * @author HP
     */
    public static class Student {

        // Private attributes [cite: 465, 470]
        private int studentId;
        private String studentName;
        private int mark;

        // Constructor [cite: 471]
        public Student(int studentId, String studentName, int mark) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.mark = mark;
        }

        // Getter methods for all attributes [cite: 472]
        public int getStudentId() {
            return studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public int getMark() {
            return mark;
        }
    }
}
