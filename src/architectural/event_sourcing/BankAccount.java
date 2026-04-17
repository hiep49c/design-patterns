package architectural.event_sourcing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * EVENT SOURCING - Tài khoản ngân hàng
 *
 * KHÔNG lưu số dư trực tiếp. Thay vào đó:
 * - Lưu TẤT CẢ event (nạp tiền, rút tiền...)
 * - Số dư = replay tất cả event từ đầu
 * - Có thể xem trạng thái tại bất kỳ thời điểm nào
 */
public class BankAccount {

    private final String accountId;
    private final String ownerName;

    // Event Store - lưu TẤT CẢ event đã xảy ra (chỉ thêm, KHÔNG SỬA, KHÔNG XÓA)
    private final List<AccountEvent> eventStore = new ArrayList<>();

    public BankAccount(String accountId, String ownerName) {
        this.accountId = accountId;
        this.ownerName = ownerName;

        // Event đầu tiên: tạo tài khoản
        appendEvent(new AccountEvent(
                AccountEvent.EventType.ACCOUNT_CREATED, 0,
                "Mở tài khoản cho " + ownerName
        ));
    }

    /** Nạp tiền → tạo event MONEY_DEPOSITED */
    public void deposit(double amount, String description) {
        if (amount <= 0) throw new IllegalArgumentException("Số tiền phải > 0");
        appendEvent(new AccountEvent(
                AccountEvent.EventType.MONEY_DEPOSITED, amount, description
        ));
    }

    /** Rút tiền → tạo event MONEY_WITHDRAWN (số âm) */
    public void withdraw(double amount, String description) {
        if (amount <= 0) throw new IllegalArgumentException("Số tiền phải > 0");
        if (amount > getBalance()) throw new IllegalStateException("Không đủ số dư!");
        appendEvent(new AccountEvent(
                AccountEvent.EventType.MONEY_WITHDRAWN, -amount, description
        ));
    }

    /** Chuyển khoản → tạo event MONEY_TRANSFERRED (số âm) */
    public void transfer(double amount, String toAccount) {
        if (amount > getBalance()) throw new IllegalStateException("Không đủ số dư!");
        appendEvent(new AccountEvent(
                AccountEvent.EventType.MONEY_TRANSFERRED, -amount,
                "Chuyển đến TK " + toAccount
        ));
    }

    /**
     * Tính số dư hiện tại bằng cách REPLAY tất cả event
     * Đây là điểm cốt lõi của Event Sourcing!
     */
    public double getBalance() {
        return eventStore.stream()
                .mapToDouble(AccountEvent::getAmount)
                .sum();
    }

    /**
     * Tính số dư tại một thời điểm trong quá khứ
     * Replay event đến vị trí chỉ định
     */
    public double getBalanceAtEvent(int eventIndex) {
        return eventStore.stream()
                .limit(eventIndex + 1)
                .mapToDouble(AccountEvent::getAmount)
                .sum();
    }

    /** Lấy toàn bộ lịch sử event (read-only) */
    public List<AccountEvent> getEventHistory() {
        return Collections.unmodifiableList(eventStore);
    }

    /** Thêm event vào store (chỉ thêm, không sửa, không xóa) */
    private void appendEvent(AccountEvent event) {
        eventStore.add(event);
    }

    public String getAccountId() { return accountId; }
    public String getOwnerName() { return ownerName; }
}
