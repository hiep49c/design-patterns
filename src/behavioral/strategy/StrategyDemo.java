package behavioral.strategy;

/**
 * DEMO - Minh họa Strategy Pattern
 *
 * Chạy class này để thấy:
 * 1. Cùng đơn hàng nhưng phí ship khác nhau tùy strategy
 * 2. Đổi strategy tại runtime bằng setStrategy()
 * 3. Thêm hình thức ship mới không cần sửa code cũ
 */
public class StrategyDemo {

    public static void main(String[] args) {
        System.out.println("=== STRATEGY PATTERN DEMO ===");
        System.out.println("Ví dụ: Tính phí vận chuyển\n");

        double weight = 2.5;   // 2.5 kg
        double distance = 50;  // 50 km

        ShippingCalculator calculator = new ShippingCalculator(new StandardShipping());

        // Strategy 1: Tiêu chuẩn
        System.out.println("--- Vận chuyển tiêu chuẩn ---");
        calculator.calculateAndDisplay(weight, distance);

        // Strategy 2: Nhanh - đổi strategy tại runtime
        System.out.println("\n--- Vận chuyển nhanh ---");
        calculator.setStrategy(new ExpressShipping());
        calculator.calculateAndDisplay(weight, distance);

        // Strategy 3: Hỏa tốc
        System.out.println("\n--- Vận chuyển hỏa tốc ---");
        calculator.setStrategy(new SameDayShipping());
        calculator.calculateAndDisplay(weight, distance);
    }
}
