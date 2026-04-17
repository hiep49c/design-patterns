package behavioral.strategy;

/** Strategy Interface - Chiến lược tính phí vận chuyển */
public interface ShippingStrategy {
    double calculateCost(double weight, double distance);
    String getName();
    String getEstimatedTime();
}
