package behavioral.strategy;

/** Concrete Strategy - Vận chuyển tiêu chuẩn */
public class StandardShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight, double distance) {
        // Công thức: 5,000 + 2,000/kg + 500/km
        return 5000 + (weight * 2000) + (distance * 500);
    }

    @Override
    public String getName() { return "Tiêu chuẩn"; }

    @Override
    public String getEstimatedTime() { return "5-7 ngày"; }
}
