package architectural.retry;

import java.util.concurrent.Callable;
import java.util.Random;

/**
 * RETRY PATTERN - Bộ thực thi với cơ chế thử lại
 *
 * Hỗ trợ 3 chiến lược backoff:
 * 1. Fixed: chờ cố định
 * 2. Exponential: tăng dần (1s, 2s, 4s...)
 * 3. Exponential + Jitter: tăng dần + ngẫu nhiên
 */
public class RetryExecutor {

    public enum BackoffStrategy {
        FIXED,                  // Chờ cố định
        EXPONENTIAL,            // Tăng dần gấp đôi
        EXPONENTIAL_WITH_JITTER // Tăng dần + ngẫu nhiên
    }

    private final int maxRetries;
    private final long baseDelayMillis;
    private final BackoffStrategy strategy;
    private final Random random = new Random();

    public RetryExecutor(int maxRetries, long baseDelayMillis, BackoffStrategy strategy) {
        this.maxRetries = maxRetries;
        this.baseDelayMillis = baseDelayMillis;
        this.strategy = strategy;
    }

    /**
     * Thực thi action với cơ chế retry
     *
     * @param action hành động cần thực hiện
     * @param actionName tên hành động (để log)
     * @return kết quả nếu thành công
     * @throws Exception nếu hết số lần thử
     */
    public <T> T execute(Callable<T> action, String actionName) throws Exception {
        Exception lastException = null;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.printf("  [Retry] Lần thử %d/%d: %s%n",
                        attempt, maxRetries, actionName);

                T result = action.call();

                System.out.println("  [Retry] ✅ Thành công ở lần thử " + attempt);
                return result;

            } catch (Exception e) {
                lastException = e;
                System.out.println("  [Retry] ❌ Lỗi: " + e.getMessage());

                if (attempt < maxRetries) {
                    long delay = calculateDelay(attempt);
                    System.out.printf("  [Retry] ⏳ Chờ %d ms trước khi thử lại...%n", delay);
                    Thread.sleep(delay);
                }
            }
        }

        System.out.println("  [Retry] 💀 Hết " + maxRetries + " lần thử. Từ bỏ!");
        throw lastException;
    }

    /** Tính thời gian chờ dựa trên strategy */
    private long calculateDelay(int attempt) {
        return switch (strategy) {
            case FIXED -> baseDelayMillis;
            case EXPONENTIAL -> baseDelayMillis * (long) Math.pow(2, attempt - 1);
            case EXPONENTIAL_WITH_JITTER -> {
                long expDelay = baseDelayMillis * (long) Math.pow(2, attempt - 1);
                // Thêm jitter: random từ 0 đến expDelay
                yield expDelay + random.nextLong(expDelay + 1);
            }
        };
    }
}
