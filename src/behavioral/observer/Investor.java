package behavioral.observer;

/**
 * Concrete Observer - Nhà đầu tư
 * Nhận thông báo khi giá cổ phiếu thay đổi.
 */
public class Investor implements StockObserver {

    private final String name;

    public Investor(String name) {
        this.name = name;
    }

    @Override
    public void update(String stockSymbol, double newPrice, double change) {
        String trend = change > 0 ? "📈 TĂNG" : change < 0 ? "📉 GIẢM" : "➡️ KHÔNG ĐỔI";
        System.out.printf("  [%s] Nhận thông báo: %s = %,.0f VND (%s %+,.0f)%n",
                name, stockSymbol, newPrice, trend, change);
    }
}
