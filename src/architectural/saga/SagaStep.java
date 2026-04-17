package architectural.saga;

/**
 * SAGA PATTERN - Định nghĩa một bước trong Saga
 *
 * Mỗi bước có:
 * - execute(): thực hiện nghiệp vụ
 * - compensate(): hoàn tác nếu bước sau thất bại
 */
public interface SagaStep {

    /** Tên bước */
    String getName();

    /**
     * Thực hiện bước này
     * @return true nếu thành công, false nếu thất bại
     */
    boolean execute();

    /**
     * Hoàn tác (compensating transaction)
     * Được gọi khi bước SAU thất bại, cần rollback bước này
     */
    void compensate();
}
