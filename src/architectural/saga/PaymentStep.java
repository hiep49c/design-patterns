package architectural.saga;

/**
 * Bước 2: Thanh toán
 * Compensate: Hoàn tiền
 */
public class PaymentStep implements SagaStep {

    private final String orderId;
    private final double amount;

    public PaymentStep(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    @Override
    public String getName() {
        return "Thanh toán";
    }

    @Override
    public boolean execute() {
        System.out.printf("  [Payment Service] Trừ %,.0f VND cho đơn #%s%n", amount, orderId);
        System.out.println("  [Payment Service] → Thanh toán thành công!");
        return true;
    }

    @Override
    public void compensate() {
        System.out.printf("  [Payment Service] ↩ HOÀN %,.0f VND cho đơn #%s%n", amount, orderId);
    }
}
