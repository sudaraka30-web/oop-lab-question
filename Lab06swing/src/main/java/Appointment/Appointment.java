/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Appointment;

/**
 *
 * @author HP
 */
public class Appointment {
    
    private String patientName;
    private String appointmentType;
    private String patientCategory;
    private double baseFee;

    // Constructor
    public Appointment(String patientName, String appointmentType, String patientCategory, double baseFee) {
        this.patientName = patientName;
        this.appointmentType = appointmentType;
        this.patientCategory = patientCategory;
        this.baseFee = baseFee;
    }

    // Getters
    public String getPatientName() { return patientName; }
    public String getAppointmentType() { return appointmentType; }
    public String getPatientCategory() { return patientCategory; }
    public double getBaseFee() { return baseFee; }

    // Logic Methods
    public double calculateFinalFee() {
        double finalFee = baseFee;

        // Apply type adjustments
        if (appointmentType.equals("Specialist")) {
            finalFee += 1500;
        } else if (appointmentType.equals("Online")) {
            finalFee -= 500;
        }

        // Apply category reductions
        if (patientCategory.equals("Child")) {
            finalFee -= 300;
        } else if (patientCategory.equals("Senior")) {
            finalFee -= 500;
        }

        return finalFee;
    }

    public String getAppointmentMessage() {
        return appointmentType + " appointment selected";
    }
}
    

