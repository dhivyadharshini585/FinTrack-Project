import java.util.*;

class FinTrackService {

    private List<Transaction> list = new ArrayList<>();

    // Add Income
    void addIncome(String title, double amount) {
        list.add(new Transaction("income", title, amount));
        System.out.println("Income added ");
    }

    // Add Expense
    void addExpense(String title, double amount) {
        list.add(new Transaction("expense", title, amount));
        System.out.println("Expense added ");
    }

    // View All Transactions
    void viewTransactions() {
        if (list.isEmpty()) {
            System.out.println("No transactions ");
            return;
        }

        System.out.println("\n--- Transactions ---");
        for (Transaction t : list) {
            System.out.println(t.type + " - " + t.title + " - Rs." + t.amount);
        }
    }

    // Calculate Total Expense
    void totalExpense() {
        double total = 0;
        for (Transaction t : list) {
            if (t.type.equals("expense")) {
                total += t.amount;
            }
        }
        System.out.println("Total Expense: Rs." + total);
    }

    // Show Balance
    void showBalance() {
        double income = 0;
        double expense = 0;

        for (Transaction t : list) {
            if (t.type.equals("income")) {
                income += t.amount;
            } else {
                expense += t.amount;
            }
        }

        double balance = income - expense;
        System.out.println("Balance: Rs." + balance);
    }
}