import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String ownerName;
    private double balance;
    private final List<Transaction> history;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        history.add(new Transaction("OPEN", initialBalance, balance));
    }

    // Thread-safe deposit
    public synchronized void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        history.add(new Transaction("DEPOSIT", amount, balance));
    }

    // Thread-safe withdraw; returns true if successful
    public synchronized boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdraw amount must be positive.");
        if (amount > balance) return false; // insufficient funds
        balance -= amount;
        history.add(new Transaction("WITHDRAW", amount, balance));
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Return a copy to avoid exposing internal list
    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }

    public void printHistory() {
        System.out.println("Time                | Type     |     Amount | Post-Balance");
        System.out.println("----------------------------------------------------------");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}
