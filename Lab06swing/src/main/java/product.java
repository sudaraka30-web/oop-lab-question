/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */

    public class product {
    private String productName;
    private double unitPrice;
    private int quantity;

    public product(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    // Logic method for calculations
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    // Logic method for inventory warning
    public String getStockStatus() {
        if (quantity < 5) {
            return "Low Stock";
        } else {
            return "Available";
        }
    }
}

