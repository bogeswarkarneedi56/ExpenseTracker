import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    private int id;
    private String name;
    private String category;
    private double amount;

    public Expense(int id, String name, String category, double amount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void display() {
        System.out.printf("%-5d %-20s %-15s ₹%.2f%n",
                id, name, category, amount);
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static double income = 0;

    public static void addExpense() {
        System.out.print("Enter Expense ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Expense Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        expenses.add(new Expense(id, name, category, amount));

        System.out.println("Expense Added Successfully!");
    }

    public static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n----------------------------------------------------");
        System.out.printf("%-5s %-20s %-15s %s%n",
                "ID", "Name", "Category", "Amount");
        System.out.println("----------------------------------------------------");

        for (Expense e : expenses) {
            e.display();
        }
    }

    public static double calculateTotalExpense() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        return total;
    }

    public static void showBalance() {
        double balance = income - calculateTotalExpense();
        System.out.println("Remaining Balance: ₹" + balance);
    }

    public static void deleteExpense() {
        System.out.print("Enter Expense ID to delete: ");
        int id = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                expenses.remove(i);
                found = true;
                System.out.println("Expense Deleted Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Expense ID not found.");
        }
    }

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      EXPENSE TRACKER SYSTEM");
        System.out.println("=================================");

        System.out.print("Enter Monthly Income: ₹");
        income = sc.nextDouble();

        int choice;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total Expenses");
            System.out.println("4. Show Remaining Balance");
            System.out.println("5. Delete Expense");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewExpenses();
                    break;

                case 3:
                    System.out.println("Total Expenses: ₹"
                            + calculateTotalExpense());
                    break;

                case 4:
                    showBalance();
                    break;

                case 5:
                    deleteExpense();
                    break;

                case 6:
                    System.out.println("Thank you for using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}