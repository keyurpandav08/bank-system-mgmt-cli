import java.util.ArrayList;

public class Account {
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    public String depositAmount(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount);
        return amount + " has been credited to your account.";
    }

    public String withdrawAmount(double amount) {
        if (amount > balance) {
            return "Insufficient balance! Withdrawal denied.";
        } else {
            balance -= amount;
            transactions.add("Withdrew: " + amount);
            return amount + " has been debited from your account.";
        }
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
}
