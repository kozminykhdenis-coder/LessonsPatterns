package Decorator;

public class Cheese extends ToppingDecorator{
    public Cheese(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", cheese";
    }

    @Override
    public double getCost() {
        return super.getCost() + 30.0;
    }
}
