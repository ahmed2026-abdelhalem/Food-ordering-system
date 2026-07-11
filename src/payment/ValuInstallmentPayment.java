package payment;

public class ValuInstallmentPayment implements PaymentMethod {
    private int months;

    public ValuInstallmentPayment(int months) {
        this.months = months;
    }

    @Override
    public void processPayment(double amount) {
        double monthlyInstallment = amount / months;
        System.out.printf("Paid $%.2f using valU Installments over %d months ($%.2f/month).\n",
                amount, months, monthlyInstallment);
    }
}