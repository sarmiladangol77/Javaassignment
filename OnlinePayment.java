abstract class Payment {
    abstract void processPayment(double amount);   //method with parameter.
}

// Subclass for CreditCard
class CreditCard extends Payment {
    void processPayment(double amount) {
        if (amount > 0) {
            System.out.println("Processing credit card payment of $" + amount);
        } else {
            throw new IllegalArgumentException("Invalid amount");
        }
    }
}

// Subclass for UPP
class UPP extends Payment {
    void processPayment(double amount) {
        if (amount > 0) {
            System.out.println("Processing UPP payment of $" + amount);
        } else {
            throw new IllegalArgumentException("Invalid amount");
        }
    }
}

// Main class
public class OnlinePayment {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCard(), new UPP() };

        for (Payment payment : payments) {
            payment.processPayment(100);  // Test with a valid amount
             payment.processPayment(-90); // Uncomment to test exception
        }
    }
}
