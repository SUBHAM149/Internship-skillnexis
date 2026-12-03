1. Project overview
Project Name: ATM Simulation System

Objective: Develop a Java-based ATM application that simulates basic banking operations securely and maintains customer account information and transaction history.
Main features
1. PIN-based login.
2. Check account balance.
3. Deposit money.
4. Withdraw money.
5. View transaction history.
6. Change ATM PIN.
7. Save account information in files.
8. Handle invalid PINs and insufficient balance.
2. Project folder structure
ATM-Simulation-System/
│
├── src/
│   ├── model/
│   │   └── Account.java
│   │
│   ├── service/
│   │   └── ATMService.java
│   │
│   ├── file/
│   │   └── FileManager.java
│   │
│   └── Main.java
│
├── data/
│   ├── accounts.txt
│   └── transactions.txt
│
└── README.md


3. Step 1 – Create Account.java
Location: src/model/Account.java

package model;

public class Account {

    private String accountNumber;
    private String holderName;
    private String pin;
    private double balance;

    public Account(String accountNumber,
                   String holderName,
                   String pin,
                   double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}



4. Step 2 – Create ATMService.java
Location: src/service/ATMService.java

package service;

import model.Account;
import java.util.ArrayList;

public class ATMService {

    private Account account;

    private ArrayList<String> transactions =
            new ArrayList<>();

    public ATMService(Account account) {
        this.account = account;
    }

    public boolean login(String pin) {
        return account.getPin().equals(pin);
    }

    public double checkBalance() {
        return account.getBalance();
    }

    public boolean deposit(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        account.deposit(amount);

        transactions.add("Deposited: Rs. " + amount);

        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        if (account.withdraw(amount)) {
            transactions.add("Withdrawn: Rs. " + amount);
            return true;
        }

        return false;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!login(oldPin) || !newPin.matches("\\d{4}")) {
            return false;
        }

        account.setPin(newPin);
        transactions.add("ATM PIN changed");

        return true;
    }

    public ArrayList<String> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public Account getAccount() {
        return account;
    }
}



5. Step 3 – Create FileManager.java
Location: src/file/FileManager.java

This class saves and loads account data and transactions.

package file;

import model.Account;
import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String ACCOUNT_FILE =
            "data/accounts.txt";

    private static final String TRANSACTION_FILE =
            "data/transactions.txt";

    public static void saveAccount(Account account) {

        File directory = new File("data");
        directory.mkdirs();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ACCOUNT_FILE))) {

            writer.write(
                account.getAccountNumber() + "," +
                account.getHolderName() + "," +
                account.getPin() + "," +
                account.getBalance()
            );

        } catch (IOException e) {
            System.out.println("Account saving error: "
                    + e.getMessage());
        }
    }

    public static Account loadAccount() {

        File file = new File(ACCOUNT_FILE);

        if (!file.exists()) {
            return new Account(
                "1001001001",
                "Subham Behera",
                "1234",
                10000
            );
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line = reader.readLine();

            if (line != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    return new Account(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Account loading error: "
                    + e.getMessage());
        }

        throw new IllegalStateException(
                "Account data could not be loaded safely.");
    }

    public static void saveTransactions(
            ArrayList<String> transactions) {

        File directory = new File("data");
        directory.mkdirs();

        try (BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter(TRANSACTION_FILE, true))) {

            for (String transaction : transactions) {
                writer.write(transaction);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Transaction saving error: "
                    + e.getMessage());
        }
    }

    public static void displayTransactions() {

        File file = new File(TRANSACTION_FILE);

        if (!file.exists()) {
            System.out.println("No transaction history found.");
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("History error: " + e.getMessage());
        }
    }
}



6. Step 4 – Create Main.java
Location: src/Main.java

This is the main ATM application.

import model.Account;
import service.ATMService;
import file.FileManager;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = FileManager.loadAccount();

        ATMService atm = new ATMService(account);

        System.out.println("==============================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("==============================");

        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3) {

            System.out.print("Enter 4-digit ATM PIN: ");
            String pin = sc.nextLine();

            if (atm.login(pin)) {
                loggedIn = true;
                break;
            }

            attempts++;
            System.out.println("Incorrect PIN! Attempts left: "
                    + (3 - attempts));
        }

        if (!loggedIn) {
            System.out.println("Account access blocked.");
            sc.close();
            return;
        }

        System.out.println("Login successful!");

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Current Balance: Rs. "
                            + atm.checkBalance());
                    break;

                case "2":
                    System.out.print("Enter deposit amount: ");

                    try {
                        double deposit =
                                Double.parseDouble(sc.nextLine());

                        if (atm.deposit(deposit)) {
                            System.out.println(
                                    "Deposit successful!");
                            FileManager.saveAccount(account);
                            FileManager.saveTransactions(
                                    new ArrayList<>(atm.getTransactions()));
                        } else {
                            System.out.println("Invalid amount!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid amount!");
                    }
                    break;

                case "3":
                    System.out.print("Enter withdrawal amount: ");

                    try {
                        double withdrawal =
                                Double.parseDouble(sc.nextLine());

                        if (atm.withdraw(withdrawal)) {
                            System.out.println(
                                    "Withdrawal successful!");
                            FileManager.saveAccount(account);
                            FileManager.saveTransactions(
                                    new ArrayList<>(atm.getTransactions()));
                        } else {
                            System.out.println(
                                    "Invalid amount or insufficient balance!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid amount!");
                    }
                    break;

                case "4":
                    System.out.println("\nTransaction History:");
                    FileManager.displayTransactions();
                    break;

                case "5":
                    System.out.print("Enter old PIN: ");
                    String oldPin = sc.nextLine();

                    System.out.print("Enter new 4-digit PIN: ");
                    String newPin = sc.nextLine();

                    if (atm.changePin(oldPin, newPin)) {
                        System.out.println("PIN changed successfully!");
                        FileManager.saveAccount(account);
                        FileManager.saveTransactions(
                                new ArrayList<>(atm.getTransactions()));
                    } else {
                        System.out.println(
                                "Incorrect old PIN or invalid new PIN!");
                    }
                    break;

                case "6":
                    FileManager.saveAccount(account);

                    System.out.println(
                            "Thank you for using our ATM!");

                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}



Note: This is an educational, single-account simulation, not a real banking system. It stores the demo PIN in plain text, so do not use real credentials or financial data. A production system needs secure PIN hashing, account locking, atomic transaction persistence, and proper authentication.
7. Sample output
==============================
       WELCOME TO ATM
==============================

Enter 4-digit ATM PIN: 1234

Login successful!

===== ATM MENU =====
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Transaction History
5. Change PIN
6. Exit

Enter choice: 1

Current Balance: Rs. 10000.0

Enter choice: 2

Enter deposit amount: 2000

Deposit successful!

Enter choice: 3

Enter withdrawal amount: 1000

Withdrawal successful!

Current Balance: Rs. 11000.0


8. How to run in VS Code
Open the terminal inside the project folder.

Compile:
javac -d out src/model/Account.java src/service/ATMService.java src/file/FileManager.java src/Main.java


Run:
java -cp out Main


The data folder and its text files are created automatically when records are saved.
9. GitHub README
🏦 ATM Simulation System Using Java
An interactive ATM Simulation application developed using Java, Object-Oriented Programming, Collections, and File Handling.
🚀 Features
- 🔐 PIN-Based Login
- 💰 Check Account Balance
- 📥 Deposit Money
- 📤 Withdraw Money
- 📜 Transaction History
- 🔑 Change ATM PIN
- 💾 File-Based Data Storage
- ⚠️ Exception Handling
🛠️ Technologies Used
- Java
- OOP
- ArrayList
- File Handling
- Exception Handling
- Scanner
📂 Project Structure
- Model – Account information
- Service – Banking operations
- File – Data persistence
- Main – ATM menu and user interaction
🎯 Objective
To simulate basic ATM banking operations and understand how Java concepts can be used to build an interactive banking application.
👨‍💻 Developer
Subham Behera
📌 Internship
Java Development – Week 4 Capstone Project
🏁 Conclusion
This project demonstrates practical Java programming skills through ATM login, banking operations, transaction tracking, and file-based storage.




10. Project testing checklist
ATM project progress
0%



[ ] Create and run the project
[ ] Test correct PIN login
[ ] Test incorrect PIN and three-attempt limit
[ ] Check account balance
[ ] Deposit money
[ ] Withdraw money
[ ] Test insufficient balance
[ ] Change PIN
[ ] Check transaction history
[ ] Restart and verify saved balance and PIN
