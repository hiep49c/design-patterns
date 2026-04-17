package architectural.circuit_breaker;

import java.util.function.Supplier;

/**
 * CIRCUIT BREAKER PATTERN
 *
 * Giống cầu dao điện: tự động ngắt khi phát hiện lỗi liên tục,
 * tự động thử lại sau một khoảng thời gian.
 *
 * Ba trạng thái: CLOSED → OPEN → HALF_OPEN → CLOSED (hoặc quay lại OPEN)
 */
public class CircuitBreaker {

    // ========================================================================
    // Ba trạng thái của Circuit Breaker
    // ========================================================================
    public enum State {
        CLOSED,     // Bình thường - cho phép request đi qua
        OPEN,       // Ngắt mạch - từ chối mọi request
        HALF_OPEN   // Thử lại - cho phép 1 request để kiểm tra
    }

    private State state = State.CLOSED;
    private int failureCount = 0;                // Số lần lỗi liên tiếp
    private final int failureThreshold;          // Ngưỡng lỗi để ngắt mạch
    private final long openTimeoutMillis;        // Thời gian chờ trước khi thử lại
    private long lastFailureTime = 0;            // Thời điểm lỗi gần nhất
    private final String name;

    public CircuitBreaker(String name, int failureThreshold, long openTimeoutMillis) {
        this.name = name;
        this.failureThreshold = failureThreshold;
        this.openTimeoutMillis = openTimeoutMillis;
    }

    /**
     * Thực thi request thông qua Circuit Breaker
     *
     * @param action    hành động cần thực hiện
     * @param fallback  hành động thay thế khi mạch đang mở
     * @return kết quả từ action hoặc fallback
     */
    public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
        // Kiểm tra trạng thái hiện tại
        if (state == State.OPEN) {
            // Kiểm tra đã hết thời gian chờ chưa
            if (System.currentTimeMillis() - lastFailureTime >= openTimeoutMillis) {
                // Chuyển sang HALF_OPEN: cho phép thử 1 request
                setState(State.HALF_OPEN);
            } else {
                // Vẫn đang OPEN → fail fast, trả về fallback
                System.out.println("  [" + name + "] ⚡ MẠCH ĐANG MỞ → Fail fast!");
                return fallback.get();
            }
        }

        try {
            // Thực hiện request
            T result = action.get();

            // Thành công → reset
            onSuccess();
            return result;

        } catch (Exception e) {
            // Thất bại → đếm lỗi
            onFailure();
            return fallback.get();
        }
    }

    /** Xử lý khi request thành công */
    private void onSuccess() {
        failureCount = 0;
        if (state == State.HALF_OPEN) {
            // HALF_OPEN + thành công → đóng mạch lại
            setState(State.CLOSED);
        }
    }

    /** Xử lý khi request thất bại */
    private void onFailure() {
        failureCount++;
        lastFailureTime = System.currentTimeMillis();

        System.out.println("  [" + name + "] Lỗi #" + failureCount
                + "/" + failureThreshold);

        if (failureCount >= failureThreshold) {
            // Vượt ngưỡng → mở mạch
            setState(State.OPEN);
        }
    }

    private void setState(State newState) {
        if (this.state != newState) {
            System.out.println("  [" + name + "] 🔄 Trạng thái: "
                    + this.state + " → " + newState);
            this.state = newState;
        }
    }

    public State getState() {
        return state;
    }
}
