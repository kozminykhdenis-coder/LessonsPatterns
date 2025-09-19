package Decorator;

public class Ham extends ToppingDecorator{
    public Ham(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", ham";
    }

    @Override
    public double getCost() {
        return super.getCost() + 50.0;
    }
}
