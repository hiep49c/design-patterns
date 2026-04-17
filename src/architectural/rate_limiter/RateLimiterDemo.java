package architectural.rate_limiter;

/**
 * DEMO - Minh họa Rate Limiter Pattern (Token Bucket)
 *
 * Chạy class này để thấy:
 * 1. Request trong giới hạn → cho phép
 * 2. Vượt giới hạn → bị từ chối (429 Too Many Requests)
 * 3. Sau một thời gian → token được bổ sung → cho phép lại
 * 4. Mỗi client có giới hạn riêng
 */
public class RateLimiterDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== RATE LIMITER PATTERN DEMO (Token Bucket) ===\n");

        // Tạo rate limiter: tối đa 5 token, bổ sung 2 token/giây
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(5, 2.0);

        // -------------------------------------------------------
        // Kịch bản 1: Gửi 8 request liên tiếp (chỉ 5 đầu được phép)
        // -------------------------------------------------------
        System.out.println("╔══ Kịch bản 1: Burst 8 request (giới hạn 5) ══╗");
        String clientA = "user-A";

        for (int i = 1; i <= 8; i++) {
            boolean allowed = limiter.allowRequest(clientA);
            System.out.printf("  Request %d: %s | Token còn: %.1f%n",
                    i,
                    allowed ? "✓ 200 OK" : "✗ 429 Too Many Requests",
                    limiter.getRemainingTokens(clientA));
        }

        // -------------------------------------------------------
        // Kịch bản 2: Chờ token bổ sung rồi gửi tiếp
        // -------------------------------------------------------
        System.out.println("\n╔══ Kịch bản 2: Chờ 2 giây (bổ sung ~4 token) ══╗");
        System.out.println("  ⏳ Đang chờ 2 giây...");
        Thread.sleep(2000);

        System.out.printf("  Token sau khi chờ: %.1f%n", limiter.getRemainingTokens(clientA));

        for (int i = 1; i <= 5; i++) {
            boolean allowed = limiter.allowRequest(clientA);
            System.out.printf("  Request %d: %s | Token còn: %.1f%n",
                    i,
                    allowed ? "✓ 200 OK" : "✗ 429 Too Many Requests",
                    limiter.getRemainingTokens(clientA));
        }

        // -------------------------------------------------------
        // Kịch bản 3: Mỗi client có giới hạn riêng
        // -------------------------------------------------------
        System.out.println("\n╔══ Kịch bản 3: Hai client độc lập ══╗");
        String clientB = "user-B";

        System.out.println("  Client A (đã dùng nhiều):");
        System.out.printf("    Token còn: %.1f%n", limiter.getRemainingTokens(clientA));

        System.out.println("  Client B (mới, xô đầy):");
        for (int i = 1; i <= 3; i++) {
            boolean allowed = limiter.allowRequest(clientB);
            System.out.printf("    Request %d: %s | Token còn: %.1f%n",
                    i,
                    allowed ? "✓ 200 OK" : "✗ 429 Too Many Requests",
                    limiter.getRemainingTokens(clientB));
        }
    }
}
