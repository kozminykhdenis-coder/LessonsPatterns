package Builder;

public class Main {
    public static void main(String[] args) {
        Pizza myPizza = new Pizza.PizzaBuilder("thin", "tomato")
                .cheese("random cheese")
                .toppings("random toppings")
                .spicy(true)
                .stuffedCrust(true)
                .build();


        Pizza simplePizza = new Pizza.PizzaBuilder("regular", "tomato")
                .build();

        Pizza cheesePizza = new Pizza.PizzaBuilder("regular", "tomato")
                .cheese("cheddar")
                .toppings("bacon, onions")
                .build();

        System.out.println(cheesePizza);
    }
}
