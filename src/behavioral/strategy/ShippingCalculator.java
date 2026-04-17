package behavioral.strategy;

/**
 * Context - Bộ tính phí vận chuyển
 *
 * Giữ tham chiếu đến strategy hiện tại.
 * Có thể đổi strategy tại runtime bằng setStrategy().
 */
public class ShippingCalculator {

    // Strategy hiện tại - có thể thay đổi tại runtime
    private ShippingStrategy strategy;

    public ShippingCalculator(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    /** Đổi strategy tại runtime */
    public void setStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    /** Tính và hiển thị phí vận chuyển - ủy quyền cho strategy */
    public void calculateAndDisplay(double weight, double distance) {
        double cost = strategy.calculateCost(weight, distance);
        System.out.printf("  Hình thức : %s%n", strategy.getName());
        System.out.printf("  Thời gian : %s%n", strategy.getEstimatedTime());
        System.out.printf("  Trọng lượng: %.1f kg | Khoảng cách: %.0f km%n", weight, distance);
        System.out.printf("  Phí ship  : %,.0f VND%n", cost);
    }
}
