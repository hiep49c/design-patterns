package structural.decorator;

/**
 * Base Decorator - Lớp trừu tượng cho tất cả decorator
 *
 * Giữ tham chiếu đến đối tượng Beverage được bọc.
 * Các concrete decorator sẽ extends class này.
 */
public abstract class BeverageDecorator implements Beverage {

    // Đối tượng đồ uống được "bọc" bên trong
    protected final Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}
