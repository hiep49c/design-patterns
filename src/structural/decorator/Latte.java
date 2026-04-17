package structural.decorator;

/** Concrete Component - Latte cơ bản */
public class Latte implements Beverage {
    @Override
    public String getDescription() {
        return "Latte";
    }

    @Override
    public double cost() {
        return 45000; // 45,000 VND
    }
}
