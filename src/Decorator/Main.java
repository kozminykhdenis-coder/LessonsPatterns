package Decorator;

public class Main {
    private static void printPizza(Pizza pizza) {
        System.out.println("Description: " + pizza.getDescription());
        System.out.println("Price: " + pizza.getCost() + " rub.");
        System.out.println("---");
    }
    public static void main(String[] args) {
        System.out.println("1. Basic pizza:");
        Pizza pizza = new BasicPizza();
        printPizza(pizza);

        System.out.println("\n2. Pizza with cheese:");
        Pizza cheesePizza = new Cheese(new BasicPizza());
        printPizza(cheesePizza);

        System.out.println("\n3. Pizza with cheese and ham:");
        Pizza cheeseHamPizza = new Ham(new Cheese(new BasicPizza()));
        printPizza(cheeseHamPizza);

        System.out.println("\n4. Pizza with all");
        Pizza pizzaWithAll = new Mushrooms(new Ham(new Cheese(new BasicPizza())));
        printPizza(pizzaWithAll);
    }
}
