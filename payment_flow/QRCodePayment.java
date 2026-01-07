package payment_flow;

public class QRCodePayment implements PaymentStrategy {
    private String qrCode;
    
    public QRCodePayment(String qrCode) {
        this.qrCode = qrCode;
    }
    
    @Override
    public boolean pay(double amount) {
        // Process QR code payment
        System.out.println("Memproses Pembayaran Menggunakan QRCode of Rp" + amount);
        // In a real implementation, this would generate a QR code and wait for confirmation
        return true;
    }
    
    @Override
    public String getPaymentMethod() {
        return "QR Code";
    }
}
