package Strategy;

public class MakeEspresso implements Cook {
    @Override
    public void MakeCoffee() {
        System.out.println("Espresso ready!");
    }
}
