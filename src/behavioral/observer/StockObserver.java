package behavioral.observer;

/** Observer Interface - Người theo dõi giá cổ phiếu */
public interface StockObserver {
    void update(String stockSymbol, double newPrice, double change);
}
