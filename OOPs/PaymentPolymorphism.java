package com.java.Assignment3;

abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    abstract void processPayment();
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI payment of " + amount + " via UPI ID: " + upiId);
        System.out.println("UPI payment verified and completed successfully.");
    }
}

class CreditCardPayment extends Payment {
    String maskedCardNumber;

    CreditCardPayment(double amount, String maskedCardNumber) {
        super(amount);
        this.maskedCardNumber = maskedCardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card payment of " + amount + " using Card: " + maskedCardNumber);
        System.out.println("Card OTP & gateway authorization completed successfully.");
    }
}

public class PaymentPolymorphism {

    public static void main(String[] args) {
        // Runtime polymorphism using abstract Payment reference
        Payment payment1 = new UPIPayment(1500.0, "minjun@okbank");
        Payment payment2 = new CreditCardPayment(3200.0, "XXXX-XXXX-XXXX-4821");

        payment1.processPayment();
        System.out.println();
        payment2.processPayment();
    }
}
// Q5. Abstract class Payment with abstract processPayment() implemented by UPIPayment and CreditCardPayment,
// demonstrating runtime polymorphism.
