package atm;

public class Main {
    public static void main(String[] args) {
        Bank myBank = new Bank();
        
        // Add some dummy accounts for testing
        myBank.addAccount(new Account("12345", "1111", 1000.00));
        myBank.addAccount(new Account("67890", "2222", 500.00));
        myBank.addAccount(new Account("11111", "3333", 0.00));

        System.out.println("Test Accounts initialized:");
        System.out.println("- Acc: 12345, PIN: 1111 (Balance: $1000.00)");
        System.out.println("- Acc: 67890, PIN: 2222 (Balance: $500.00)");
        System.out.println("- Acc: 11111, PIN: 3333 (Balance: $0.00)");
        
        ATM atm = new ATM(myBank);
        atm.start();
    }
}
