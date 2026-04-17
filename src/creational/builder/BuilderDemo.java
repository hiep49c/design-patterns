package creational.builder;

/**
 * DEMO - Minh họa Builder Pattern
 *
 * Chạy class này để thấy:
 * 1. Tạo đơn hàng đơn giản (chỉ có thông tin bắt buộc)
 * 2. Tạo đơn hàng đầy đủ (có mã giảm giá, ghi chú, gói quà...)
 * 3. Code dễ đọc nhờ method chaining
 */
public class BuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== BUILDER PATTERN DEMO ===\n");

        // -------------------------------------------------------
        // Đơn hàng 1: Đơn giản - chỉ có thông tin bắt buộc
        // -------------------------------------------------------
        System.out.println("--- Đơn hàng đơn giản ---");
        Order simpleOrder = new Order.Builder("Nguyễn Văn A")
                .addItem("Áo thun trắng")
                .addItem("Quần jean")
                .build();
        System.out.println(simpleOrder);

        // -------------------------------------------------------
        // Đơn hàng 2: Đầy đủ - có tất cả thông tin tùy chọn
        // -------------------------------------------------------
        System.out.println("\n--- Đơn hàng đầy đủ ---");
        Order fullOrder = new Order.Builder("Trần Thị B")
                .addItem("Laptop Dell XPS 15")
                .addItem("Chuột không dây")
                .addItem("Bàn phím cơ")
                .shippingAddress("123 Nguyễn Huệ, Q1, TP.HCM")
                .paymentMethod("Thẻ tín dụng")
                .discountCode("SALE50")
                .note("Giao giờ hành chính")
                .giftWrap(true)
                .build();
        System.out.println(fullOrder);

        // -------------------------------------------------------
        // Đơn hàng 3: Lỗi - không có sản phẩm
        // -------------------------------------------------------
        System.out.println("\n--- Đơn hàng lỗi (không có sản phẩm) ---");
        try {
            Order invalidOrder = new Order.Builder("Lê Văn C")
                    .build(); // Sẽ throw exception!
        } catch (IllegalStateException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}
