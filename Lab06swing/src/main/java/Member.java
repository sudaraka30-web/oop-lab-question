/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Member {

    private String memberName;
    private String membershipType; // "Regular" or "Premium"
    private boolean newsletterSelected;
    private int numberOfMonths;

    // Constructor
    public Member(String memberName, String membershipType, boolean newsletterSelected, int numberOfMonths) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.newsletterSelected = newsletterSelected;
        this.numberOfMonths = numberOfMonths;
    }

    // Getters
    public String getMemberName() { return memberName; }
    public String getMembershipType() { return membershipType; }
    public int getNumberOfMonths() { return numberOfMonths; }
    
    public String getNewsletterText() {
        return newsletterSelected ? "Yes" : "No"; // Inline if condition
    }

    // Logic Method
    public double getMembershipFee() {
        double monthlyFee = 0;
        
        if (membershipType.equals("Premium")) {
            monthlyFee = 2500;
        } else {
            monthlyFee = 1000;
        }
        
        double totalFee = monthlyFee * numberOfMonths;
        
        if (newsletterSelected) {
            totalFee += 200; // Flat addon charge
        }
        
        return totalFee;
    }

}
