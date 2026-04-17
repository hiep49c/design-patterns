package creational.factory_method;

/**
 * Abstract Creator - Bộ xử lý thanh toán trừu tượng
 *
 * Định nghĩa quy trình thanh toán chung (processPayment),
 * nhưng KHÔNG biết cụ thể loại Payment nào sẽ được tạo.
 *
 * Factory Method: createPayment() - để subclass quyết định tạo loại Payment nào.
 */
public abstract class PaymentProcessor {

    /**
     * FACTORY METHOD - Phương thức trừu tượng
     * Subclass sẽ override để tạo loại Payment cụ thể.
     * Đây chính là "điểm mở rộng" của pattern.
     */
    public abstract Payment createPayment();

    /**
     * Quy trình thanh toán chung - KHÔNG phụ thuộc vào loại Payment cụ thể
     * Sử dụng factory method để lấy đối tượng Payment
     */
    public void processPayment(double amount) {
        // Bước 1: Tạo đối tượng Payment thông qua factory method
        Payment payment = createPayment();

        // Bước 2: Thực hiện quy trình chung
        System.out.println("\n========================================");
        System.out.println("Bắt đầu thanh toán qua: " + payment.getPaymentMethod());
        System.out.println("========================================");

        // Bước 3: Gọi phương thức pay - hành vi cụ thể tùy loại Payment
        payment.pay(amount);

        System.out.println("========================================\n");
    }
}
