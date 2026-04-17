package architectural.rate_limiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * RATE LIMITER - Token Bucket Algorithm
 *
 * Mỗi client có một "xô" chứa token:
 * - Mỗi request tiêu tốn 1 token
 * - Token được bổ sung đều đặn (refill)
 * - Nếu hết token → request bị từ chối (HTTP 429)
 * - Cho phép burst: nếu xô đầy, có thể gửi nhiều request liên tiếp
 *
 * Thread-safe nhờ ConcurrentHashMap và synchronized.
 */
public class TokenBucketRateLimiter {

    private final int maxTokens;           // Số token tối đa trong xô
    private final double refillRate;       // Số token bổ sung mỗi giây
    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    /**
     * @param maxTokens  số token tối đa (ví dụ: 10)
     * @param refillRate số token bổ sung mỗi giây (ví dụ: 2.0)
     */
    public TokenBucketRateLimiter(int maxTokens, double refillRate) {
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
    }

    /**
     * Kiểm tra và tiêu thụ 1 token cho client
     *
     * @param clientId ID của client
     * @return true nếu được phép, false nếu bị giới hạn
     */
    public boolean allowRequest(String clientId) {
        Bucket bucket = buckets.computeIfAbsent(clientId,
                k -> new Bucket(maxTokens, refillRate));
        return bucket.tryConsume();
    }

    /**
     * Lấy số token còn lại của client
     */
    public double getRemainingTokens(String clientId) {
        Bucket bucket = buckets.get(clientId);
        return bucket != null ? bucket.getTokens() : maxTokens;
    }

    // ========================================================================
    // Inner class: Bucket cho mỗi client
    // ========================================================================
    private static class Bucket {
        private double tokens;
        private final int maxTokens;
        private final double refillRate;
        private long lastRefillTime;

        Bucket(int maxTokens, double refillRate) {
            this.tokens = maxTokens; // Bắt đầu với xô đầy
            this.maxTokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefillTime = System.currentTimeMillis();
        }

        synchronized boolean tryConsume() {
            refill();

            if (tokens >= 1) {
                tokens -= 1;
                return true; // Cho phép
            }
            return false; // Từ chối - hết token
        }

        synchronized double getTokens() {
            refill();
            return tokens;
        }

        /** Bổ sung token dựa trên thời gian đã trôi qua */
        private void refill() {
            long now = System.currentTimeMillis();
            double elapsed = (now - lastRefillTime) / 1000.0; // Giây
            double newTokens = elapsed * refillRate;

            if (newTokens > 0) {
                tokens = Math.min(maxTokens, tokens + newTokens);
                lastRefillTime = now;
            }
        }
    }
}
