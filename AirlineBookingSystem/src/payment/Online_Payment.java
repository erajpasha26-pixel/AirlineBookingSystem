package payment;


public class Online_Payment implements Payment {

    private String walletId; // e.g., JazzCash / EasyPaisa account

    public Online_Payment(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[Online Payment] Sending PKR " + String.format("%.2f", amount)
                + " from wallet: " + walletId + "...");
        System.out.println("[Online Payment] Transaction successful!");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Online (Wallet: " + walletId + ")";
    }
}
