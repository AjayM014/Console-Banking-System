
import java.util.ArrayList;

public class BankAccount {

    private String accountHolder;
    private int accountNumber;
    protected double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public BankAccount(String name, int number, double balance) {
        this.accountHolder = name;
        this.accountNumber = number;
        this.balance = balance;

        transactions.add(new Transaction("Account Created", balance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
        transactions.add(new Transaction("Deposit", amount));

        System.out.println("Deposit successful!");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount));

        System.out.println("Withdrawal successful!");
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }

    public void showTransactions() {
        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction t : transactions) {
            t.display();
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
