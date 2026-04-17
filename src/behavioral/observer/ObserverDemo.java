package behavioral.observer;

/**
 * DEMO - Minh họa Observer Pattern
 *
 * Chạy class này để thấy:
 * 1. Nhiều nhà đầu tư đăng ký theo dõi sàn
 * 2. Khi giá thay đổi, TẤT CẢ đều nhận thông báo
 * 3. Nhà đầu tư hủy đăng ký sẽ không nhận thông báo nữa
 */
public class ObserverDemo {

    public static void main(String[] args) {
        System.out.println("=== OBSERVER PATTERN DEMO ===\n");

        // Tạo sàn giao dịch (Subject)
        StockExchange exchange = new StockExchange();

        // Tạo nhà đầu tư (Observers)
        Investor investor1 = new Investor("Anh Minh");
        Investor investor2 = new Investor("Chị Lan");
        Investor investor3 = new Investor("Anh Tuấn");

        // Đăng ký theo dõi
        exchange.subscribe(investor1);
        exchange.subscribe(investor2);
        exchange.subscribe(investor3);

        // Giá thay đổi → tất cả 3 nhà đầu tư nhận thông báo
        exchange.setPrice("VNM", 80000);
        exchange.setPrice("FPT", 120000);

        // Anh Tuấn hủy đăng ký
        System.out.println("\n--- Anh Tuấn hủy theo dõi ---");
        exchange.unsubscribe(investor3);

        // Giá thay đổi → chỉ 2 nhà đầu tư nhận thông báo
        exchange.setPrice("VNM", 85000);
    }
}
