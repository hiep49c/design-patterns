package structural.decorator;

/** Concrete Decorator - Thêm sữa */
public class MilkDecorator extends BeverageDecorator {

    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        // Thêm mô tả "Sữa" vào mô tả đồ uống gốc
        return beverage.getDescription() + " + Sữa";
    }

    @Override
    public double cost() {
        // Cộng thêm giá sữa vào giá đồ uống gốc
        return beverage.cost() + 10000; // +10,000 VND
    }
}
