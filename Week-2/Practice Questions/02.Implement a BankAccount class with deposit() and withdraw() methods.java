
public class BankAccount {

    // Attributes
    String accountHolder;
    double balance;

    // Constructor
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Display account details
    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Available Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Subham", 5000);

        account.displayBalance();

        account.deposit(2000);

        account.withdraw(1500);

        account.displayBalance();
    }
}

OUTPUT
-------
Account Holder: Subham
Available Balance: 5000.0
Deposited: 2000.0
Withdrawn: 1500.0
Account Holder: Subham
Available Balance: 5500.0
