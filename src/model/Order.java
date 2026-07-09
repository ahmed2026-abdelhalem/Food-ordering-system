package model;

import java.util.ArrayList;
import java.util.List;
import payment.PaymentMethod;
import payment.CashPayment;
import service.NotificationService;

public class Order {
    private List<MenuItem> items;
    private PaymentMethod paymentMethod;
    private NotificationService notificationService;

    public Order() {
        this.items = new ArrayList<>();
        this.notificationService = new NotificationService();
    }

    public void displayOrderItems() {
        System.out.println("\n--- Current Items in Order ---");
        for (MenuItem item : items) {
            System.out.println("- " + item);
        }
    }

    public void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.getName() + " added to your order.");
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double calculateTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Order is empty! Cannot checkout.");
            return;
        }

        System.out.println("\n========================");
        System.out.println("     ORDER SUMMARY      ");
        System.out.println("========================");
        for (MenuItem item : items) {
            System.out.printf("%-15s $%.2f\n", item.getName(), item.getPrice());
        }
        double total = calculateTotal();
        System.out.println("------------------------");
        System.out.printf("Total Price:    $%.2f\n", total);
        System.out.println("========================");

        if (paymentMethod != null) {
            paymentMethod.processPayment(total);
        } else {
            System.out.println("No payment method selected! Defaulting to Cash.");
            new CashPayment().processPayment(total);
        }

        notificationService.sendNotification("Your order has been placed successfully! total paid: $" + total);
    }
}