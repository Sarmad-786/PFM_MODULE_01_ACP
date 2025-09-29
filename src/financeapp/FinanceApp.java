/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package financeapp;
import java.io.*;
import java.util.*;
/**
 *
 * @author sbt
 */
public class FinanceApp {
    static Scanner sc = new Scanner(System.in);
    static String monthFile = "";  // current month file name

    public static void main(String[] args) {
        // Start me month puchhna
        System.out.print("Enter current month (example: Sep2025): ");
        String month = sc.nextLine().trim();
        monthFile = "records_" + month + ".txt";

        while (true) {
            System.out.println("\n=== Personal Finance Manager (" + month + ") ===");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Records");
            System.out.println("4. Show Balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = 0;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // buffer clear
            } catch (Exception e) {
                System.out.println("Invalid input! Number dalo.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    addIncome();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    viewRecords();
                    break;
                case 4:
                    showBalance();
                    break;
                case 5:
                    System.out.println("Exiting... Shukriya!");
                    return;
                default:
                    System.out.println("Ghalat choice! Dobara try karo.");
            }
        }
    }

    // Income add karna
    public static void addIncome() {
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter category (Salary, Bonus, etc): ");
        String category = sc.nextLine();
        System.out.print("Enter details: ");
        String details = sc.nextLine();

        Income income = new Income(amount, category, details);
        saveTransaction(income);
        System.out.println("Income saved!");
    }

    // Expense add karna
    public static void addExpense() {
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter category (Food, Rent, etc): ");
        String category = sc.nextLine();
        System.out.print("Enter details: ");
        String details = sc.nextLine();

        Expense expense = new Expense(amount, category, details);
        saveTransaction(expense);
        System.out.println("Expense saved!");
    }

    // Records ko file me save karna
    public static void saveTransaction(Transaction t) {
        try (FileWriter fw = new FileWriter(monthFile, true)) {
            fw.write(t.toString() + "\n");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // Records ko read aur display karna
    public static void viewRecords() {
        System.out.println("\n--- All Records for " + monthFile + " ---");
        try (BufferedReader br = new BufferedReader(new FileReader(monthFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Abhi koi record nahi hai.");
        }
    }

    // Show balance for current month
    public static void showBalance() {
        double totalIncome = 0;
        double totalExpense = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(monthFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\s+"); // split by spaces
                if (parts.length >= 2) {
                    String type = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    if (type.equalsIgnoreCase("Income")) {
                        totalIncome += amount;
                    } else if (type.equalsIgnoreCase("Expense")) {
                        totalExpense += amount;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Abhi koi record nahi hai.");
        }

        double balance = totalIncome - totalExpense;
        System.out.println("\n===== Balance Summary (" + monthFile + ") =====");
        System.out.println("Total Income   : " + totalIncome);
        System.out.println("Total Expenses : " + totalExpense);
        System.out.println("Balance        : " + balance);
        System.out.println("=====================================");
    }
}
