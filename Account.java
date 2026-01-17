package backend;

public class Account {
    protected int accountNumber;
    protected String name;
    protected double balance;

    Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient Balance");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    double getBalance() {
        return balance;
    }

    double calculateInterest() {
        return 0;
    }
}
