import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String category;
    double amount;

    Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();
        double budget = 0;
        double total = 0;

        while (true) {
            System.out.println("\n===== SMART EXPENSE TRACKER =====");
            System.out.println("1. Set Budget");
            System.out.println("2. Add Expense");
            System.out.println("3. View Expenses");
            System.out.println("4. Budget Summary");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Enter monthly budget: ");
                        double b = Double.parseDouble(sc.nextLine());
                        if (Double.isFinite(b) && b > 0) {
                            budget = b;
                            System.out.println("Budget set successfully!");
                        } else {
                            System.out.println("Invalid budget!");
                        }
                        break;
                    case 2:
                        System.out.print("Enter category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter amount: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        if (Double.isFinite(amount) && amount > 0) {
                            expenses.add(new Expense(category, amount));
                            total += amount;
                            System.out.println("Expense added successfully!");
                        } else {
                            System.out.println("Invalid amount!");
                        }
                        break;
                    case 3:
                        System.out.println("\n--- Expense History ---");
                        if (expenses.isEmpty()) {
                            System.out.println("No expenses found.");
                        }
                        for (Expense e : expenses) {
                            System.out.println(e.category + " : Rs." + e.amount);
                        }
                        break;
                    case 4:
                        System.out.println("\n--- Budget Summary ---");
                        System.out.println("Budget: Rs." + budget);
                        System.out.println("Total Expenses: Rs." + total);
                        System.out.println("Remaining: Rs." + (budget - total));
                        if (budget == 0) {
                            System.out.println("Please set a budget.");
                        } else if (total > budget) {
                            System.out.println("Warning: Budget exceeded!");
                        } else {
                            System.out.println("You are within your budget.");
                        }
                        break;
                    case 5:
                        System.out.println("Thank you!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter valid input!");
            }
        }
    }
}
