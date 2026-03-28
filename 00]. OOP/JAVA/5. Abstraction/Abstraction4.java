//📝 Problem Statement:
//Design a system for online payments. You need to:
//Create an interface called Payable with method makePayment(double amount).
//Create an abstract class Payment which:
//Implements Payable
//Contains a String transactionId and an abstract method validate().
//Implements makePayment() with some common steps.
//Create two classes: CreditCardPayment and UPIPayment which:
//Extend Payment
//Implement the validate() method in their own way.
//Use polymorphism to process different payments.


interface Payable {
    void makePayment(double amount);
}

abstract class Payment implements Payable {
    protected String transactionId;

    public Payment(String transactionId) {
        this.transactionId = transactionId;
    }

    abstract boolean validate();

    public void makePayment(double amount) {
        if (validate()) {
            System.out.println("Payment of $" + amount + " done using " + this.getClass().getSimpleName().replace("Payment", "") + ". Transaction ID: " + transactionId);
        } else {
            System.out.println("Payment failed. Invalid credentials.");
        }
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;

    public CreditCardPayment(String transactionId, String cardNumber) {
        super(transactionId);
        this.cardNumber = cardNumber;
    }

    boolean validate() {
        System.out.println("Validating credit card...");
        return cardNumber.length() == 16;
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(String transactionId, String upiId) {
        super(transactionId);
        this.upiId = upiId;
    }

    boolean validate() {
        System.out.println("Validating UPI credentials...");
        return upiId.contains("@");
    }
}

public class Abstraction4 {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment("TXN1001", "1234567812345678");
        p1.makePayment(250.0);

        System.out.println();

        Payment p2 = new UPIPayment("TXN1002", "user@upi");
        p2.makePayment(250.0);
    }
}