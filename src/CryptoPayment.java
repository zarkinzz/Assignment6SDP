// Concrete strategy: CryptoPayment implements the PaymentStrategy interface, allowing payment via cryptocurrency using a wallet address.
public class CryptoPayment implements PaymentStrategy {
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Cryptocurrency: " + walletAddress);
    }
}
