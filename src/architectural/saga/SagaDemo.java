package architectural.saga;

/**
 * DEMO - Minh họa Saga Pattern (Orchestration)
 *
 * Chạy class này để thấy:
 * 1. Saga thành công: tất cả bước hoàn thành
 * 2. Saga thất bại: bước 3 lỗi → compensate bước 2 và bước 1
 */
public class SagaDemo {

    public static void main(String[] args) {
        System.out.println("=== SAGA PATTERN DEMO ===");
        System.out.println("Ví dụ: Quy trình đặt hàng e-commerce\n");

        // -------------------------------------------------------
        // Kịch bản 1: Tất cả bước thành công
        // -------------------------------------------------------
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║  KỊCH BẢN 1: ĐẶT HÀNG THÀNH CÔNG  ║");
        System.out.println("╚══════════════════════════════════════╝");

        SagaOrchestrator saga1 = new SagaOrchestrator();
        saga1.addStep(new OrderStep("ORD-001"));
        saga1.addStep(new PaymentStep("ORD-001", 5000000));
        saga1.addStep(new InventoryStep("LAPTOP-001", 1, false)); // Không lỗi
        saga1.execute();

        // -------------------------------------------------------
        // Kịch bản 2: Bước 3 (tồn kho) thất bại → rollback
        // -------------------------------------------------------
        System.out.println("\n\n╔══════════════════════════════════════╗");
        System.out.println("║  KỊCH BẢN 2: HẾT HÀNG → ROLLBACK   ║");
        System.out.println("╚══════════════════════════════════════╝");

        SagaOrchestrator saga2 = new SagaOrchestrator();
        saga2.addStep(new OrderStep("ORD-002"));
        saga2.addStep(new PaymentStep("ORD-002", 3000000));
        saga2.addStep(new InventoryStep("PHONE-999", 1, true)); // Giả lập HẾT HÀNG
        saga2.execute();

        // Kết quả kịch bản 2:
        // Bước 1: Tạo đơn → OK
        // Bước 2: Thanh toán → OK
        // Bước 3: Tồn kho → THẤT BẠI
        // → Compensate bước 2: Hoàn tiền
        // → Compensate bước 1: Hủy đơn
    }
}
