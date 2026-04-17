package architectural.event_sourcing;

import java.util.List;

/**
 * DEMO - Minh họa Event Sourcing Pattern
 *
 * Chạy class này để thấy:
 * 1. Mọi thao tác đều được lưu dưới dạng event
 * 2. Số dư được tính bằng cách replay event
 * 3. Có thể xem trạng thái tại bất kỳ thời điểm nào
 * 4. Lịch sử đầy đủ, không mất dữ liệu
 */
public class EventSourcingDemo {

    public static void main(String[] args) {
        System.out.println("=== EVENT SOURCING PATTERN DEMO ===");
        System.out.println("Ví dụ: Tài khoản ngân hàng\n");

        // Tạo tài khoản
        BankAccount account = new BankAccount("ACC-001", "Nguyễn Văn A");

        // Thực hiện các giao dịch
        account.deposit(10000000, "Lương tháng 1");
        account.deposit(5000000, "Thưởng Tết");
        account.withdraw(2000000, "Trả tiền nhà");
        account.transfer(1500000, "ACC-002");
        account.deposit(3000000, "Lương tháng 2");
        account.withdraw(500000, "Ăn uống");

        // -------------------------------------------------------
        // Hiển thị toàn bộ lịch sử event
        // -------------------------------------------------------
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║  LỊCH SỬ GIAO DỊCH - TK: " + account.getAccountId()
                + " (" + account.getOwnerName() + ")");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");

        List<AccountEvent> history = account.getEventHistory();
        for (int i = 0; i < history.size(); i++) {
            System.out.println("║ " + (i + 1) + ". " + history.get(i));
        }

        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf("║  SỐ DƯ HIỆN TẠI: %,.0f VND%n", account.getBalance());
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        // -------------------------------------------------------
        // Xem số dư tại các thời điểm khác nhau (time travel!)
        // -------------------------------------------------------
        System.out.println("\n--- Time Travel: Số dư tại từng thời điểm ---");
        for (int i = 0; i < history.size(); i++) {
            System.out.printf("  Sau event %d: %,15.0f VND  (%s)%n",
                    i + 1, account.getBalanceAtEvent(i), history.get(i).getType());
        }
    }
}
