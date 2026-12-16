package payment;


public class Card_Payment implements Payment {

    private String cardNumber;

    public Card_Payment(String cardNumber) {
        // Store only last 4 digits for security
        this.cardNumber = cardNumber.length() >= 4
                ? "**** **** **** " + cardNumber.substring(cardNumber.length() - 4)
                : "****";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[Card Payment] Charging PKR " + String.format("%.2f", amount)
                + " to card: " + cardNumber + "...");
        System.out.println("[Card Payment] Payment authorized!");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Credit/Debit Card (" + cardNumber + ")";
    }
}
