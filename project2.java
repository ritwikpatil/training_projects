package projects;

import java.util.ArrayList;
import java.util.Scanner;

abstract class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() { 
        return accountNumber; 
    }
    public String getAccountHolderName() { 
        return accountHolderName; 
    }
    public double getBalance() { 
        return balance; 
    }
    public void setBalance(double balance) { 
        this.balance = balance; 
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        }
    }

    public abstract boolean withdraw(double amount);

    public void displayDetails() {
        System.out.println("Acc No: " + accountNumber + " | Name: " + accountHolderName + " | Balance: ₹" + balance);
    }
}

class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (getBalance() - amount >= MIN_BALANCE) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: ₹" + amount);
            return true;
        } else {
            System.out.println("Error: Minimum balance of ₹1000 required.");
            return false;
        }
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (getBalance() + OVERDRAFT_LIMIT >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: ₹" + amount);
            return true;
        } else {
            System.out.println("Error: Overdraft limit exceeded.");
            return false;
        }
    }
}

class BankService {
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private int nextAccNo = 101;

    public void createAccount(String name, double balance, int type) {
        BankAccount account;
        if (type == 1) {
            account = new SavingsAccount(nextAccNo++, name, balance);
        } else {
            account = new CurrentAccount(nextAccNo++, name, balance);
        }
        accounts.add(account);
        System.out.println("Account created! Account Number: " + account.getAccountNumber());
    }

    private BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) return acc;
        }
        return null;
    }

    public void depositMoney(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) acc.deposit(amount);
        else System.out.println("Account not found.");
    }

    public void withdrawMoney(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) acc.withdraw(amount);
        else System.out.println("Account not found.");
    }

    public void transferMoney(int fromAccNo, int toAccNo, double amount) {
        BankAccount from = findAccount(fromAccNo);
        BankAccount to = findAccount(toAccNo);

        if (from != null && to != null) {
            if (from.withdraw(amount)) {
                to.deposit(amount);
                System.out.println("Transfer Successful!");
            }
        } else {
            System.out.println("One or both accounts not found.");
        }
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) System.out.println("No accounts registered.");
        for (BankAccount acc : accounts) acc.displayDetails();
    }
}

public class project2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        while (true) {
            System.out.println("\n===== Welcome to Web Plus Bank =====");
            System.out.println("1. Create Account\n2. Deposit\n3. Withdraw\n4. Transfer\n5. View All Accounts\n6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 6) break;

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Select Account Type (1. Savings, 2. Current): ");
                    int type = sc.nextInt();
                    service.createAccount(name, bal, type);
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    int dAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    service.depositMoney(dAcc, sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    int wAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    service.withdrawMoney(wAcc, sc.nextDouble());
                    break;
                case 4:
                    System.out.print("From Account Number: ");
                    int fAcc = sc.nextInt();
                    System.out.print("To Account Number: ");
                    int tAcc = sc.nextInt();
                    System.out.print("Amount: ");
                    service.transferMoney(fAcc, tAcc, sc.nextDouble());
                    break;
                case 5:
                    service.displayAllAccounts();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}