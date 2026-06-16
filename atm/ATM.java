package atm;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Account currentAccount;
    private Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("\n==================================");
        System.out.println("  Welcome to the Java ATM System");
        System.out.println("==================================");
        
        while (true) {
            if (currentAccount == null) {
                authenticate();
            } else {
                displayMenu();
            }
        }
    }

    private void authenticate() {
        System.out.print("\nEnter Account Number (or 'exit' to quit): ");
        String accountNumber = scanner.nextLine();
        
        if (accountNumber.equalsIgnoreCase("exit")) {
            System.out.println("Thank you for using the ATM. Goodbye!");
            System.exit(0);
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        currentAccount = bank.authenticateUser(accountNumber, pin);

        if (currentAccount == null) {
            System.out.println("-> Error: Authentication failed. Invalid Account Number or PIN.");
        } else {
            System.out.println("-> Authentication successful!");
        }
    }

    private void displayMenu() {
        System.out.println("\n----------- ATM Menu -----------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Cash");
        System.out.println("3. Withdraw Cash");
        System.out.println("4. Transaction History");
        System.out.println("5. Logout");
        System.out.println("--------------------------------");
        System.out.print("Choose an option: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdrawal();
                    break;
                case 4:
                    showHistory();
                    break;
                case 5:
                    System.out.println("-> Logging out...");
                    currentAccount = null;
                    break;
                default:
                    System.out.println("-> Error: Invalid option. Please choose a number between 1 and 5.");
            }
        } catch (InputMismatchException e) {
            System.out.println("-> Error: Invalid input. Please enter a valid number.");
            scanner.nextLine(); // Clear the bad input
        }
    }

    private void checkBalance() {
        System.out.printf("-> Current Balance: $%.2f%n", currentAccount.getBalance());
    }

    private void handleDeposit() {
        System.out.print("Enter amount to deposit: $");
        try {
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            currentAccount.deposit(amount);
            System.out.printf("-> Successfully deposited $%.2f%n", amount);
        } catch (InputMismatchException e) {
            System.out.println("-> Error: Invalid input. Please enter a numeric amount.");
            scanner.nextLine(); // Clear the bad input
        } catch (IllegalArgumentException e) {
            System.out.println("-> Error: " + e.getMessage());
        }
    }

    private void handleWithdrawal() {
        System.out.print("Enter amount to withdraw: $");
        try {
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            currentAccount.withdraw(amount);
            System.out.printf("-> Successfully withdrew $%.2f%n", amount);
        } catch (InputMismatchException e) {
            System.out.println("-> Error: Invalid input. Please enter a numeric amount.");
            scanner.nextLine(); // Clear the bad input
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("-> Error: " + e.getMessage());
        }
    }

    private void showHistory() {
        System.out.println("\n--- Transaction History ---");
        var history = currentAccount.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                System.out.println(t.toString());
            }
        }
        System.out.println("---------------------------");
    }
}
