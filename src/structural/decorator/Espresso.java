package structural.decorator;

/** Concrete Component - Espresso cơ bản */
public class Espresso implements Beverage {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double cost() {
        return 35000; // 35,000 VND
    }
}
