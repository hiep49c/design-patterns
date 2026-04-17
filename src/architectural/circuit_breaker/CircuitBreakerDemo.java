package architectural.circuit_breaker;

/**
 * DEMO - Minh họa Circuit Breaker Pattern
 *
 * Kịch bản:
 * 1. API hoạt động bình thường → CLOSED
 * 2. API bị sập → lỗi 3 lần → chuyển OPEN
 * 3. Đang OPEN → fail fast (không gọi API)
 * 4. Hết timeout → HALF_OPEN → thử lại
 * 5. API hoạt động lại → CLOSED
 */
public class CircuitBreakerDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== CIRCUIT BREAKER PATTERN DEMO ===\n");

        ExternalPaymentAPI api = new ExternalPaymentAPI();

        // Circuit Breaker: ngắt sau 3 lỗi, thử lại sau 2 giây
        CircuitBreaker breaker = new CircuitBreaker("PaymentCB", 3, 2000);

        // --- Giai đoạn 1: API hoạt động bình thường ---
        System.out.println("═══ Giai đoạn 1: API bình thường ═══");
        for (int i = 1; i <= 3; i++) {
            String result = breaker.execute(
                    () -> api.charge(100000),           // Action
                    () -> "Fallback: Đã lưu để xử lý sau" // Fallback
            );
            System.out.println("  Request " + i + ": " + result);
        }

        // --- Giai đoạn 2: API bị sập ---
        api.setDown(true);
        System.out.println("═══ Giai đoạn 2: API bị sập ═══");
        for (int i = 4; i <= 8; i++) {
            String result = breaker.execute(
                    () -> api.charge(100000),
                    () -> "Fallback: Đã lưu để xử lý sau"
            );
            System.out.println("  Request " + i + ": " + result
                    + " | State: " + breaker.getState());
        }

        // --- Giai đoạn 3: Chờ timeout, API hoạt động lại ---
        System.out.println("\n═══ Giai đoạn 3: Chờ 2 giây... ═══");
        Thread.sleep(2100);
        api.setDown(false);

        System.out.println("═══ Giai đoạn 4: Thử lại (HALF_OPEN) ═══");
        for (int i = 9; i <= 11; i++) {
            String result = breaker.execute(
                    () -> api.charge(100000),
                    () -> "Fallback: Đã lưu để xử lý sau"
            );
            System.out.println("  Request " + i + ": " + result
                    + " | State: " + breaker.getState());
        }
    }
}
