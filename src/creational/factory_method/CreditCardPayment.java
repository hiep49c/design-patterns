package creational.factory_method;

/**
 * Concrete Product - Thanh toán bằng thẻ tín dụng
 *
 * Triển khai cụ thể logic thanh toán qua thẻ tín dụng,
 * bao gồm xác thực thẻ, trừ tiền và hoàn tiền.
 */
public class CreditCardPayment implements Payment {

    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        // Logic thanh toán qua thẻ tín dụng: xác thực thẻ -> liên hệ ngân hàng -> trừ tiền
        System.out.println("[Thẻ tín dụng] Thanh toán " + amount + " VND qua thẻ " + maskCard());
        System.out.println("  → Xác thực thẻ... OK");
        System.out.println("  → Liên hệ ngân hàng... OK");
        System.out.println("  → Trừ tiền thành công!");
    }

    @Override
    public void refund(double amount) {
        System.out.println("[Thẻ tín dụng] Hoàn " + amount + " VND về thẻ " + maskCard());
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    /**
     * Ẩn số thẻ, chỉ hiện 4 số cuối (bảo mật)
     */
    private String maskCard() {
        return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
    }
}
