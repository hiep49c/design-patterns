package structural.adapter;

/**
 * Adaptee - Dịch vụ bên thứ ba (Stripe) với API KHÁC HOÀN TOÀN
 *
 * Stripe nhận tiền theo CENTS (xu) và USD, không phải VND.
 * Chúng ta KHÔNG THỂ sửa class này (thư viện bên ngoài).
 */
public class StripeAPI {

    /**
     * API của Stripe - nhận cents (xu) và currency code
     * Hoàn toàn khác với interface PaymentGateway của chúng ta
     */
    public String charge(int amountInCents, String currencyCode) {
        System.out.println("  [Stripe API] Charging " + amountInCents
                + " cents (" + currencyCode + ")");
        // Giả lập xử lý thanh toán
        return "stripe_txn_" + System.currentTimeMillis();
    }

    public void refundTransaction(String transactionId) {
        System.out.println("  [Stripe API] Refunding transaction: " + transactionId);
    }
}
