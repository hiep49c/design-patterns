package structural.facade;

/**
 * FACADE - Gói toàn bộ quy trình đặt hàng phức tạp vào MỘT method đơn giản
 *
 * Client chỉ cần gọi placeOrder() thay vì phải tương tác với
 * 4 hệ thống con khác nhau (Inventory, Payment, Shipping, Notification).
 */
public class OrderFacade {

    // Các hệ thống con phức tạp
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public OrderFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    /**
     * MỘT method duy nhất - ẩn toàn bộ sự phức tạp bên trong
     *
     * Quy trình: Kiểm tra kho → Thanh toán → Tạo đơn ship → Gửi email
     * Client KHÔNG cần biết chi tiết từng bước
     */
    public boolean placeOrder(String customerId, String productId,
                              int quantity, double totalAmount,
                              String address, String email) {

        String orderId = "ORD-" + System.currentTimeMillis();
        System.out.println("╔══ Bắt đầu đặt hàng #" + orderId + " ══╗\n");

        // Bước 1: Kiểm tra tồn kho
        System.out.println("Bước 1: Kiểm tra tồn kho");
        if (!inventoryService.checkStock(productId, quantity)) {
            System.out.println("✗ Hết hàng! Đặt hàng thất bại.");
            return false;
        }

        // Bước 2: Xử lý thanh toán
        System.out.println("\nBước 2: Xử lý thanh toán");
        if (!paymentService.processPayment(customerId, totalAmount)) {
            System.out.println("✗ Thanh toán thất bại!");
            return false;
        }

        // Bước 3: Trừ tồn kho
        System.out.println("\nBước 3: Cập nhật tồn kho");
        inventoryService.reduceStock(productId, quantity);

        // Bước 4: Tạo đơn vận chuyển
        System.out.println("\nBước 4: Tạo đơn vận chuyển");
        String trackingCode = shippingService.createShipment(orderId, address);

        // Bước 5: Gửi email xác nhận
        System.out.println("\nBước 5: Gửi thông báo");
        notificationService.sendOrderConfirmation(email, orderId, trackingCode);

        System.out.println("\n╚══ Đặt hàng thành công! ══╝");
        return true;
    }
}
