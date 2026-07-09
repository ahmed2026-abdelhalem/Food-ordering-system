package payment;

public class CashPayment implements PaymentMethod {
    public void processPayment(double amount) {
        System.out.println("Paid $" + amount + " using Cash.");
    }
}