package structural.decorator;

/**
 * DEMO - Minh họa Decorator Pattern
 *
 * Chạy class này để thấy:
 * 1. Đồ uống cơ bản có giá gốc
 * 2. Mỗi topping thêm giá và mô tả
 * 3. Có thể kết hợp tùy ý mà không cần tạo class mới
 */
public class DecoratorDemo {

    static void printOrder(Beverage beverage) {
        System.out.printf("  %-40s %,.0f VND%n", beverage.getDescription(), beverage.cost());
    }

    public static void main(String[] args) {
        System.out.println("=== DECORATOR PATTERN DEMO ===");
        System.out.println("Ví dụ: Menu quán cà phê\n");

        // Đồ uống 1: Espresso không topping
        System.out.println("--- Đơn hàng 1: Espresso đơn giản ---");
        Beverage order1 = new Espresso();
        printOrder(order1);

        // Đồ uống 2: Latte + Sữa + Đường
        // Decorator bọc lồng nhau: Sugar(Milk(Latte))
        System.out.println("\n--- Đơn hàng 2: Latte + Sữa + Đường ---");
        Beverage order2 = new Latte();
        order2 = new MilkDecorator(order2);      // Bọc thêm sữa
        order2 = new SugarDecorator(order2);      // Bọc thêm đường
        printOrder(order2);

        // Đồ uống 3: Espresso + Sữa + Sữa + Whip Cream (double sữa!)
        System.out.println("\n--- Đơn hàng 3: Espresso + Double Sữa + Whip Cream ---");
        Beverage order3 = new Espresso();
        order3 = new MilkDecorator(order3);       // Sữa lần 1
        order3 = new MilkDecorator(order3);       // Sữa lần 2 (double!)
        order3 = new WhipCreamDecorator(order3);  // Whip cream
        printOrder(order3);

        // Tổng kết
        System.out.println("\n--- Tổng kết ---");
        printOrder(order1);
        printOrder(order2);
        printOrder(order3);
    }
}
