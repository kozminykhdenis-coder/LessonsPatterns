package Strategy;

public class Main {


    public static void main(String[] args) {
        CoffeeMaker coffeeMaker = new CoffeeMaker();

        coffeeMaker.setCook(new MakeEspresso());
        coffeeMaker.makeCoffee();

        coffeeMaker.setCook(new MakeLatte());
        coffeeMaker.makeCoffee();

        coffeeMaker.setCook(new MakeCappuccino());
        coffeeMaker.makeCoffee();
    }
}
