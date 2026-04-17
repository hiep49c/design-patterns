package behavioral.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Subject - Sàn giao dịch chứng khoán
 *
 * Quản lý danh sách observers và thông báo khi giá thay đổi.
 */
public class StockExchange {

    // Danh sách observers đăng ký theo dõi
    private final List<StockObserver> observers = new ArrayList<>();
    // Bảng giá hiện tại
    private final Map<String, Double> stockPrices = new HashMap<>();

    /** Đăng ký theo dõi */
    public void subscribe(StockObserver observer) {
        observers.add(observer);
        System.out.println("[Sàn] Thêm nhà đầu tư mới. Tổng: " + observers.size());
    }

    /** Hủy đăng ký */
    public void unsubscribe(StockObserver observer) {
        observers.remove(observer);
        System.out.println("[Sàn] Nhà đầu tư rời đi. Tổng: " + observers.size());
    }

    /** Cập nhật giá → tự động thông báo tất cả observers */
    public void setPrice(String symbol, double newPrice) {
        double oldPrice = stockPrices.getOrDefault(symbol, 0.0);
        double change = newPrice - oldPrice;
        stockPrices.put(symbol, newPrice);

        System.out.printf("%n[Sàn] %s: %,.0f → %,.0f (%+,.0f)%n",
                symbol, oldPrice, newPrice, change);

        // Thông báo tất cả observers
        notifyObservers(symbol, newPrice, change);
    }

    /** Gửi thông báo đến tất cả observers đã đăng ký */
    private void notifyObservers(String symbol, double price, double change) {
        for (StockObserver observer : observers) {
            observer.update(symbol, price, change);
        }
    }
}
