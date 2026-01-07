package payment_flow;

public interface PaymentStrategy {
    boolean pay(double amount);
    String getPaymentMethod();
}