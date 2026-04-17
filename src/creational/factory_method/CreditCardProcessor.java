package creational.factory_method;

/**
 * Concrete Creator - Bộ xử lý thanh toán thẻ tín dụng
 *
 * Override factory method để tạo CreditCardPayment.
 * Khi cần thêm loại thẻ mới, chỉ cần tạo thêm Processor mới
 * mà KHÔNG cần sửa code cũ (Open/Closed Principle).
 */
public class CreditCardProcessor extends PaymentProcessor {

    private final String cardNumber;

    public CreditCardProcessor(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    /**
     * Factory Method - Tạo đối tượng CreditCardPayment
     */
    @Override
    public Payment createPayment() {
        return new CreditCardPayment(cardNumber);
    }
}
