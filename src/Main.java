// Main class to demonstrate the Strategy Pattern, where different payment methods can be used for processing orders dynamically.
public class Main {
    public static void main(String[] args) {
        // Client chooses the payment strategy
        PaymentStrategy creditCard = new CreditCardPayment("1234-5678-9876-5432");
        PaymentStrategy paypal = new PayPalPayment("customer@example.com");
        PaymentStrategy crypto = new CryptoPayment("1A2B3C4D5E6F7G8H9I");

        // Creating an order with CreditCard payment strategy
        Order order1 = new Order(creditCard);
        order1.processOrder(100.50);

        // Changing payment strategy to PayPal for another order
        order1.setPaymentStrategy(paypal);
        order1.processOrder(200.75);

        // Changing payment strategy to Cryptocurrency for another order
        order1.setPaymentStrategy(crypto);
        order1.processOrder(150.20);
    }
}
