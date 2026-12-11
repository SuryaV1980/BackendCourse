package others2;

// Task 5: Abstraction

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
        System.out.println("UPI Payment: " + amount);
        System.out.println("UPI ID: " + upiId);
    }
}

class CreditCardPayment extends Payment {

    String cardNumber;

    CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment: " + amount);
        System.out.println("Card Number: " + cardNumber);
    }
}

public class AbstractionTask {

    public static void main(String[] args) {

        // Task 5: Abstraction and Runtime Polymorphism

        Payment p1 = new UPIPayment(2500, "surya@upi");
        Payment p2 = new CreditCardPayment(5000, "1234567890123456");

        p1.processPayment();
        p2.processPayment();
    }
}
