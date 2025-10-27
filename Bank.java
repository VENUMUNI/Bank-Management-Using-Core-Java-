package BANK_PROJECT;

import java.util.HashMap;
import java.util.Scanner;

class Account {
    private String username;
    private String password;
    private double balance;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("\nAmount deposited: " + amount);
        System.out.println("Total Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("\nAmount withdrawn: " + amount);
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void getMiniStatement() {
        System.out.println("\n----- Mini Statement -----");
        System.out.println("Username: " + username);
        System.out.println("Current Balance: " + balance);
    }
}

class BankingSystem {
    private HashMap<String, Account> accounts;

    public BankingSystem() {
        accounts = new HashMap<>();
    }

    public void createAccount(String username, String password) {
        if (accounts.containsKey(username)) {
            System.out.println("Username already exists!");
        } else {
            accounts.put(username, new Account(username, password));
            System.out.println("\nAccount created successfully.");
            System.out.println("------- Welcome to JAVA Bank -------");
        }
    }

    public Account login(String username, String password) {
        if (accounts.containsKey(username)) {
            Account acc = accounts.get(username);
            if (acc.checkPassword(password)) {
                System.out.println("Login Successful!");
                return acc;
            } else {
                System.out.println("Invalid password!");
            }
        } else {
            System.out.println("Invalid username!");
        }
        return null;
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingSystem bank = new BankingSystem();

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();
                    bank.createAccount(username, password);
                    break;

                case "2":
                    System.out.print("Enter username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();
                    Account account = bank.login(uname, pass);

                    if (account != null) {
                        while (true) {
                            System.out.println("\n----- Welcome to JAVA Bank -----");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Mini Statement");
                            System.out.println("5. Logout");
                            System.out.print("Enter choice (1-5): ");
                            String subChoice = sc.nextLine();

                            switch (subChoice) {
                                case "1":
                                    System.out.print("Enter amount to deposit: ");
                                    double depositAmt = Double.parseDouble(sc.nextLine());
                                    account.deposit(depositAmt);
                                    break;

                                case "2":
                                    System.out.print("Enter amount to withdraw: ");
                                    double withdrawAmt = Double.parseDouble(sc.nextLine());
                                    account.withdraw(withdrawAmt);
                                    break;

                                case "3":
                                    System.out.println("Current Balance: " + account.getBalance());
                                    break;

                                case "4":
                                    account.getMiniStatement();
                                    break;

                                case "5":
                                    System.out.println("\n-------- THANK YOU, VISIT AGAIN --------");
                                    break;

                                default:
                                    System.out.println("Invalid choice!");
                            }
                            if (subChoice.equals("5"))
                                break;
                        }
                    }
                    break;

                case "3":
                    System.out.println("\n------ THANK YOU ------");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
