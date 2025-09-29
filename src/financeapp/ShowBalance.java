/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package financeapp;
import java.io.*;
/**
 *
 * @author sbt
 */
public class ShowBalance {
    
    // Method jo file se balance calculate karega
    public void displayBalance() {
        double totalIncome = 0;
        double totalExpense = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("records.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("  "); // split on double space
                String type = parts[0];
                double amount = Double.parseDouble(parts[1]);

                if (type.equalsIgnoreCase("Income")) {
                    totalIncome += amount;
                } else if (type.equalsIgnoreCase("Expense")) {
                    totalExpense += amount;
                }
            }
        } catch (IOException e) {
            System.out.println("Abhi koi record nahi hai balance ke liye.");
        }

        double balance = totalIncome - totalExpense;

        System.out.println("\n===== Balance Summary =====");
        System.out.println("Total Income   : " + totalIncome);
        System.out.println("Total Expenses : " + totalExpense);
        System.out.println("Balance        : " + balance);
        System.out.println("===========================\n");
    }
}


