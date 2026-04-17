package structural.adapter;

/**
 * ADAPTER - Cầu nối giữa hệ thống (PaymentGateway) và Stripe API
 *
 * Adapter "dịch" từ interface của chúng ta sang API của Stripe:
 * - Chuyển VND → USD → cents
 * - Gọi đúng method của Stripe
 * - Trả về kết quả theo format của chúng ta
 */
public class StripeAdapter implements PaymentGateway {

    // Giữ tham chiếu đến đối tượng Stripe (Adaptee)
    private final StripeAPI stripeAPI;
    private static final double VND_TO_USD_RATE = 0.000040; // Tỷ giá giả lập

    public StripeAdapter(StripeAPI stripeAPI) {
        this.stripeAPI = stripeAPI;
    }

    /**
     * "Dịch" từ pay(VND) sang charge(cents, USD)
     *
     * Quy trình chuyển đổi:
     * 1. VND → USD (nhân tỷ giá)
     * 2. USD → cents (nhân 100)
     * 3. Gọi Stripe API
     * 4. Trả về true/false thay vì transaction ID
     */
    @Override
    public boolean pay(double amountVND) {
        System.out.println("[Adapter] Chuyển đổi: " + amountVND + " VND → USD → cents");

        // Bước 1: Chuyển VND sang USD
        double amountUSD = amountVND * VND_TO_USD_RATE;

        // Bước 2: Chuyển USD sang cents (Stripe yêu cầu)
        int amountInCents = (int) (amountUSD * 100);

        System.out.println("[Adapter] " + amountVND + " VND = " + amountInCents + " cents USD");

        // Bước 3: Gọi Stripe API với format đúng
        String transactionId = stripeAPI.charge(amountInCents, "USD");

        // Bước 4: Chuyển đổi kết quả về format của chúng ta
        boolean success = transactionId != null && !transactionId.isEmpty();
        System.out.println("[Adapter] Kết quả: " + (success ? "Thành công" : "Thất bại"));
        return success;
    }

    @Override
    public String getGatewayName() {
        return "Stripe (via Adapter)";
    }
}
