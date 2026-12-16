package payment;


public class Cash_Payment implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("[Cash Payment] Processing PKR " + String.format("%.2f", amount) + " in cash...");
        System.out.println("[Cash Payment] Payment successful!");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
}
