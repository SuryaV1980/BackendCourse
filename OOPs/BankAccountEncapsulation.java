package com.java.Assignment3;

class SecureBankAccount {
    private String accountHolderName;
    private double balance;

    SecureBankAccount(String accountHolderName, double initialBalance) {
        this.accountHolderName = accountHolderName;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName != null && !accountHolderName.trim().isEmpty()) {
            this.accountHolderName = accountHolderName;
        }
    }

    // Only getter for balance so it cannot be modified directly from outside
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Withdrawal failed for " + amount + ": Insufficient balance (" + balance + ")");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        }
    }
}

public class BankAccountEncapsulation {

    public static void main(String[] args) {
        SecureBankAccount account = new SecureBankAccount("Kim Chaeyoung", 5000.0);

        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Initial Balance: " + account.getBalance());

        account.withdraw(2000.0);
        account.withdraw(4000.0); // Exceeds available balance
        account.deposit(1500.0);

        account.setAccountHolderName("Kim Chaeyoung-Lee");
        System.out.println("Updated Holder: " + account.getAccountHolderName());
        System.out.println("Final Balance: " + account.getBalance());
    }
}
// Q3. Banking application demonstrating encapsulation with private fields,
// getters, controlled setters, and validated withdraw() method.
