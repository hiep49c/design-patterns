package architectural.event_sourcing;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * EVENT SOURCING - Sự kiện tài khoản ngân hàng
 *
 * Mỗi event ghi lại MỘT hành động đã xảy ra (immutable - không thể sửa).
 * Event = sự thật đã xảy ra trong quá khứ.
 */
public class AccountEvent {

    /** Các loại event */
    public enum EventType {
        ACCOUNT_CREATED,    // Tạo tài khoản
        MONEY_DEPOSITED,    // Nạp tiền
        MONEY_WITHDRAWN,    // Rút tiền
        MONEY_TRANSFERRED   // Chuyển khoản
    }

    // Tất cả field là final → immutable (không thể sửa sau khi tạo)
    private final EventType type;
    private final double amount;
    private final String description;
    private final LocalDateTime timestamp;

    public AccountEvent(EventType type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public EventType getType() { return type; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return String.format("[%s] %-20s | %+15,.0f VND | %s",
                time, type, amount, description);
    }
}
