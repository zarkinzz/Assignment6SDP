// Strategy interface defining a common method for different payment methods to implement, allowing flexible payment processing.
interface PaymentStrategy {
    void pay(double amount);
}
