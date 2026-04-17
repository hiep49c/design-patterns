package behavioral.strategy;

/** Concrete Strategy - Vận chuyển nhanh */
public class ExpressShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight, double distance) {
        // Phí gấp đôi tiêu chuẩn
        return 10000 + (weight * 4000) + (distance * 1000);
    }

    @Override
    public String getName() { return "Nhanh"; }

    @Override
    public String getEstimatedTime() { return "2-3 ngày"; }
}
