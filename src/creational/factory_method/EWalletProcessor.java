package creational.factory_method;

/**
 * Concrete Creator - Bộ xử lý thanh toán ví điện tử
 *
 * Override factory method để tạo EWalletPayment.
 */
public class EWalletProcessor extends PaymentProcessor {

    private final String walletId;

    public EWalletProcessor(String walletId) {
        this.walletId = walletId;
    }

    /**
     * Factory Method - Tạo đối tượng EWalletPayment
     */
    @Override
    public Payment createPayment() {
        return new EWalletPayment(walletId);
    }
}
