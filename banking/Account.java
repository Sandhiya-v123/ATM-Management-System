package banking;
import java.util.ArrayList;
public class Account {
    private String accountHolder;
    private double balance;
    private int pin;
    private ArrayList<String> transactionHistory;

    public Account(String accountHolder, double initialBalance, int pin) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.pin = pin;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }
    public boolean verifyPin(int enteredPin) {
        return enteredPin == pin;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter a positive value.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println("Deposit successful! New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter a positive value.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdraw: " + amount);
        System.out.println("Withdrawal successful! New Balance: " + balance);
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }   
    public void showHistory() {
        System.out.println("---- Transaction History ----");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }
}
