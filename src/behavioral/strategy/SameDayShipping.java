package behavioral.strategy;

/** Concrete Strategy - Giao trong ngày (hỏa tốc) */
public class SameDayShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight, double distance) {
        // Phí cao nhất, có phí tối thiểu 50,000
        double cost = 20000 + (weight * 8000) + (distance * 2000);
        return Math.max(cost, 50000);
    }

    @Override
    public String getName() { return "Hỏa tốc (trong ngày)"; }

    @Override
    public String getEstimatedTime() { return "Trong ngày"; }
}
