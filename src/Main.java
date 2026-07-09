import model.MenuItem;
import model.Order;
import payment.CardPayment;

public class Main {
    public static void main(String[] args) {
        MenuItem burger = new MenuItem("Burger", 8.99);
        MenuItem fries = new MenuItem("Fries", 3.49);
        MenuItem soda = new MenuItem("Soda", 1.99);

        Order customerOrder = new Order();

        customerOrder.addItem(burger);
        customerOrder.addItem(fries);
        customerOrder.addItem(soda);

        customerOrder.displayOrderItems();

        customerOrder.setPaymentMethod(new CardPayment());

        customerOrder.checkout();
    }
}