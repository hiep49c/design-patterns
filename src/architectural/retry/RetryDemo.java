package architectural.retry;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * DEMO - Minh họa Retry Pattern
 *
 * Chạy class này để thấy:
 * 1. Lỗi tạm thời → retry thành công sau vài lần
 * 2. Lỗi vĩnh viễn → retry hết số lần rồi thất bại
 * 3. Exponential backoff: thời gian chờ tăng dần
 */
public class RetryDemo {

    public static void main(String[] args) {
        System.out.println("=== RETRY PATTERN DEMO ===\n");

        // -------------------------------------------------------
        // Kịch bản 1: Lỗi tạm thời - thành công ở lần thử thứ 3
        // -------------------------------------------------------
        System.out.println("╔══ Kịch bản 1: Lỗi tạm thời (thành công lần 3) ══╗");
        AtomicInteger callCount1 = new AtomicInteger(0);

        RetryExecutor retryFixed = new RetryExecutor(
                5, 200, RetryExecutor.BackoffStrategy.FIXED);

        try {
            String result = retryFixed.execute(() -> {
                int count = callCount1.incrementAndGet();
                if (count < 3) {
                    throw new RuntimeException("Connection timeout");
                }
                return "Dữ liệu từ API: {status: OK}";
            }, "Gọi API lấy dữ liệu");

            System.out.println("  Kết quả: " + result);
        } catch (Exception e) {
            System.out.println("  Thất bại hoàn toàn: " + e.getMessage());
        }

        // -------------------------------------------------------
        // Kịch bản 2: Lỗi vĩnh viễn - thất bại sau tất cả lần thử
        // -------------------------------------------------------
        System.out.println("\n╔══ Kịch bản 2: Lỗi vĩnh viễn (Exponential Backoff) ══╗");

        RetryExecutor retryExp = new RetryExecutor(
                4, 100, RetryExecutor.BackoffStrategy.EXPONENTIAL);

        try {
            retryExp.execute(() -> {
                throw new RuntimeException("Service unavailable (503)");
            }, "Gọi Payment Service");
        } catch (Exception e) {
            System.out.println("  Kết quả cuối: " + e.getMessage());
        }
    }
}
