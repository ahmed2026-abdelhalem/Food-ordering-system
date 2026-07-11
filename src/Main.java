import model.MenuItem;
import model.Order;
import payment.CardPayment;
import payment.CashPayment;
import payment.ValuInstallmentPayment;

public class Main {
    public static void main(String[] args) {
        MenuItem burger = new MenuItem("Burger", 8.99);
        MenuItem fries = new MenuItem("Fries", 3.49);
        MenuItem soda = new MenuItem("Soda", 1.99);

        System.out.println("--- Creating Order 1 (Card Payment) ---");
        Order order1 = new Order.OrderBuilder()
                .addItem(burger)
                .addItem(fries)
                .withPaymentMethod(new CardPayment())
                .build();

        order1.checkout();

        System.out.println("\n--- Creating Order 2 (valU Installments) ---");
        Order order2 = new Order.OrderBuilder()
                .addItem(burger)
                .addItem(soda)
                .withPaymentMethod(new ValuInstallmentPayment(6))
                .build();

        order2.checkout();
    }
}