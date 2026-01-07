package payment_flow;

public class PaymentContext {
    private PaymentStrategy paymentStrategy;
    
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    public boolean processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment strategy not set");
        }
        return paymentStrategy.pay(amount);
    }
    
    public String getPaymentMethod() {
        if (paymentStrategy == null) {
            return "Not selected";
        }
        return paymentStrategy.getPaymentMethod();
    }
}
