package banking;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---- Account Setup - User sets their own PIN ----
        System.out.println("===== Welcome! Let's set up your account =====");
        System.out.print("Set your 4-digit PIN: ");
        int userPin = sc.nextInt();

        Account myAccount = new Account("Sandhiya", 5000, userPin);
        System.out.println("Account created successfully!\n");

        // ---- PIN Login Section ----
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3 && !loggedIn) {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = sc.nextInt();

            if (myAccount.verifyPin(enteredPin)) {
                loggedIn = true;
                System.out.println("Login successful! Welcome.");
            } else {
                attempts++;
                System.out.println("Wrong PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("Too many wrong attempts. Card blocked!");
            sc.close();
            return;
        }

        // ---- ATM Menu Section ----
        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    myAccount.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    myAccount.withdraw(withdrawAmount);
                    break;
                case 3:
                    myAccount.checkBalance();
                    break;
                case 4:
                    myAccount.showHistory();
                    break;
                case 5:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}

