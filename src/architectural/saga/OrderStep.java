package architectural.saga;

/**
 * Bước 1: Tạo đơn hàng
 * Compensate: Hủy đơn hàng
 */
public class OrderStep implements SagaStep {

    private final String orderId;

    public OrderStep(String orderId) {
        this.orderId = orderId;
    }

    @Override
    public String getName() {
        return "Tạo đơn hàng";
    }

    @Override
    public boolean execute() {
        System.out.println("  [Order Service] Tạo đơn hàng #" + orderId);
        System.out.println("  [Order Service] → Trạng thái: PENDING");
        return true; // Giả lập thành công
    }

    @Override
    public void compensate() {
        System.out.println("  [Order Service] ↩ HỦY đơn hàng #" + orderId);
        System.out.println("  [Order Service] → Trạng thái: CANCELLED");
    }
}
