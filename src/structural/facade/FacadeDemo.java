package structural.facade;

/**
 * DEMO - Minh họa Facade Pattern
 *
 * Chạy class này để thấy:
 * 1. Client chỉ gọi MỘT method placeOrder()
 * 2. Facade tự động điều phối 4 hệ thống con
 * 3. Client không cần biết chi tiết bên trong
 */
public class FacadeDemo {

    public static void main(String[] args) {
        System.out.println("=== FACADE PATTERN DEMO ===\n");

        // Client chỉ cần tạo Facade và gọi MỘT method
        OrderFacade orderFacade = new OrderFacade();

        orderFacade.placeOrder(
                "KH001",                    // Mã khách hàng
                "LAPTOP-001",               // Mã sản phẩm
                1,                          // Số lượng
                25000000,                   // Tổng tiền (25 triệu VND)
                "123 Nguyễn Huệ, Q1, HCM", // Địa chỉ
                "customer@email.com"        // Email
        );

        // So sánh: Nếu KHÔNG dùng Facade, client phải tự gọi:
        // inventoryService.checkStock(...)
        // paymentService.processPayment(...)
        // inventoryService.reduceStock(...)
        // shippingService.createShipment(...)
        // notificationService.sendOrderConfirmation(...)
        // → Phức tạp và dễ sai thứ tự!
    }
}
