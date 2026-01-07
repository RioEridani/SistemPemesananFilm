package payment_flow;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cardholderName;
    private String expiryMonth;
    private String expiryYear;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String cardholderName, 
                            String expiryMonth, String expiryYear, String cvv) {
        this.cardNumber = cardNumber;
        this.cardholderName = cardholderName;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.cvv = cvv;
    }
    
    @Override
    public boolean pay(double amount) {
        // Process credit card payment
        System.out.println("Memproses Pembayaran Menggunakan CreditCard of Rp" + amount);
        System.out.println("Card: ****" + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Cardholder: " + cardholderName);
        // In a real implementation, this would connect to a payment gateway
        return true;
    }
    
    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }
}
