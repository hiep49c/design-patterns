package architectural.saga;

/**
 * Bước 3: Trừ tồn kho
 * Compensate: Hoàn lại tồn kho
 *
 * Có thể cấu hình để giả lập THẤT BẠI (hết hàng)
 */
public class InventoryStep implements SagaStep {

    private final String productId;
    private final int quantity;
    private final boolean simulateFailure; // Giả lập lỗi để test compensate

    public InventoryStep(String productId, int quantity, boolean simulateFailure) {
        this.productId = productId;
        this.quantity = quantity;
        this.simulateFailure = simulateFailure;
    }

    @Override
    public String getName() {
        return "Trừ tồn kho";
    }

    @Override
    public boolean execute() {
        System.out.println("  [Inventory Service] Kiểm tra tồn kho: " + productId + " x" + quantity);

        if (simulateFailure) {
            // Giả lập hết hàng → trigger compensate cho các bước trước
            System.out.println("  [Inventory Service] ✗ HẾT HÀNG! Không đủ tồn kho.");
            return false;
        }

        System.out.println("  [Inventory Service] → Trừ tồn kho thành công!");
        return true;
    }

    @Override
    public void compensate() {
        System.out.println("  [Inventory Service] ↩ HOÀN LẠI tồn kho: " + productId + " x" + quantity);
    }
}
