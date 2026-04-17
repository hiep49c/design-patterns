package structural.decorator;

/** Concrete Decorator - Thêm đường */
public class SugarDecorator extends BeverageDecorator {

    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Đường";
    }

    @Override
    public double cost() {
        return beverage.cost() + 5000; // +5,000 VND
    }
}
