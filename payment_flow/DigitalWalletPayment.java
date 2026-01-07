package payment_flow;

public class DigitalWalletPayment implements PaymentStrategy {
    private String walletType;
    private String accountId;
    
    public DigitalWalletPayment(String walletType, String accountId) {
        this.walletType = walletType;
        this.setAccountId(accountId);
    }
    
    @Override
    public boolean pay(double amount) {
        // Process digital wallet payment
        System.out.println("Memproses " + walletType + " payment of Rp" + amount);
        // In a real implementation, this would connect to the wallet provider's API
        return true;
    }
    
    @Override
    public String getPaymentMethod() {
        return walletType;
    }

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
}
