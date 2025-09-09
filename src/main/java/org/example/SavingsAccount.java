package org.example;

public class SavingsAccount {
    double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
        System.out.println("New Balance: " + balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("New Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}
