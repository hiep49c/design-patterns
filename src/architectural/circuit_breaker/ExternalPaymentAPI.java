package architectural.circuit_breaker;

/**
 * Service bên ngoài (giả lập) - có thể bị lỗi
 */
public class ExternalPaymentAPI {

    private boolean isDown = false;

    /** Bật/tắt giả lập lỗi */
    public void setDown(boolean down) {
        this.isDown = down;
        System.out.println("\n  [External API] " + (down ? "❌ BỊ SẬP!" : "✅ HOẠT ĐỘNG LẠI!") + "\n");
    }

    /** Gọi API thanh toán - có thể throw exception nếu đang sập */
    public String charge(double amount) {
        if (isDown) {
            throw new RuntimeException("Connection timeout - Service unavailable");
        }
        return String.format("Thanh toán %,.0f VND thành công! (txn_%d)", amount, System.currentTimeMillis());
    }
}
