package creational.factory_method;

/**
 * DEMO - Minh họa Factory Method Pattern
 *
 * Chạy class này để thấy:
 * 1. Cùng một quy trình processPayment() nhưng tạo ra các loại Payment khác nhau
 * 2. Thêm phương thức thanh toán mới không cần sửa code cũ
 * 3. Client code (main) không cần biết chi tiết từng loại Payment
 */
public class FactoryMethodDemo {

    public static void main(String[] args) {
        System.out.println("=== FACTORY METHOD PATTERN DEMO ===");
        System.out.println("Ví dụ: Hệ thống thanh toán đa phương thức\n");

        // Tạo processor cho thẻ tín dụng
        PaymentProcessor creditCardProcessor = new CreditCardProcessor("4111111111111234");

        // Tạo processor cho ví điện tử
        PaymentProcessor eWalletProcessor = new EWalletProcessor("momo_user_001");

        // Cùng gọi processPayment() nhưng kết quả khác nhau
        // vì mỗi processor tạo ra loại Payment khác nhau
        creditCardProcessor.processPayment(500000);
        eWalletProcessor.processPayment(200000);

        // -------------------------------------------------------
        // Để thêm phương thức thanh toán mới (ví dụ: chuyển khoản ngân hàng),
        // chỉ cần:
        // 1. Tạo class BankTransferPayment implements Payment
        // 2. Tạo class BankTransferProcessor extends PaymentProcessor
        // KHÔNG cần sửa bất kỳ code nào ở trên!
        // -------------------------------------------------------
    }
}
