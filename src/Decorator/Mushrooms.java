package Decorator;

public class Mushrooms extends ToppingDecorator{
    public Mushrooms(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", mushrooms.";
    }

    @Override
    public double getCost() {
        return super.getCost() + 35;
    }
}
