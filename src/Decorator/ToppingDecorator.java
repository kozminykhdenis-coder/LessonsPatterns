package Decorator;

public abstract class ToppingDecorator implements Pizza{
    protected Pizza pizza; // что бы был доступ в подклассах

    public ToppingDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
      return pizza.getDescription();
    }

    @Override
    public double getCost() {
        return pizza.getCost();
    }
}
