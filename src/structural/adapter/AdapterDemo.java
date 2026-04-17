package structural.adapter;

/**
 * DEMO - Minh họa Adapter Pattern
 *
 * Chạy class này để thấy:
 * 1. Client code chỉ làm việc với PaymentGateway interface
 * 2. Adapter "dịch" từ VND sang cents/USD cho Stripe
 * 3. Thêm gateway mới chỉ cần thêm Adapter, không sửa client code
 */
public class AdapterDemo {

    /**
     * Client code - chỉ biết PaymentGateway, KHÔNG biết Stripe
     */
    static void processOrder(PaymentGateway gateway, double amount) {
        System.out.println("Xử lý đơn hàng qua: " + gateway.getGatewayName());
        boolean result = gateway.pay(amount);
        System.out.println("Kết quả thanh toán: " + (result ? "✓ Thành công" : "✗ Thất bại"));
    }

    public static void main(String[] args) {
        System.out.println("=== ADAPTER PATTERN DEMO ===\n");

        // Tạo Stripe API (thư viện bên thứ ba)
        StripeAPI stripeAPI = new StripeAPI();

        // Bọc Stripe trong Adapter để tương thích với hệ thống
        PaymentGateway stripeGateway = new StripeAdapter(stripeAPI);

        // Client code dùng PaymentGateway interface bình thường
        processOrder(stripeGateway, 500000); // 500,000 VND
    }
}
