/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package financeapp;

/**
 *
 * @author sbt
 */
public class Expense extends Transaction {
    public Expense(double amount, String category, String details) {
        super("Expense", amount, category, details);
    }
}

