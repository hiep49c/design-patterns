package structural.decorator;

/** Concrete Decorator - Thêm whipped cream */
public class WhipCreamDecorator extends BeverageDecorator {

    public WhipCreamDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Whip Cream";
    }

    @Override
    public double cost() {
        return beverage.cost() + 15000; // +15,000 VND
    }
}
