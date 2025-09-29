/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package financeapp;

/**
 *
 * @author sbt
 */
public class Transaction {
    
    
    private String type;     // Income ya Expense
    private double amount;   // Paisa
    private String category; // kis cheez ke liye
    private String details;  // extra info

    // Constructor
    public Transaction(String type, double amount, String category, String details) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.details = details;
    }

    // Getters (Encapsulation)
    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDetails() {
        return details;
    }

    // Output ko readable format mein dikhane ke liye
    @Override
    public String toString() {
        return type + "  " + amount + "  " + category + "  " + details;
    }
}


