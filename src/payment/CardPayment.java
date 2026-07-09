package payment;

public class CardPayment implements PaymentMethod {
    public void processPayment(double amount) {
        System.out.println("Paid $" + amount + " using Credit/Debit Card.");
    }
}