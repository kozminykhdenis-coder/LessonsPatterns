package Strategy;

public class CoffeeMaker {
    private Cook cook;

    public void setCook(Cook cook) {
        this.cook = cook;
    }

    public void makeCoffee() {
        if(cook == null){
            System.out.println("null");
            return;
        }
        cook.MakeCoffee();
    }
}
