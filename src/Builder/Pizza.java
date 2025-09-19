package Builder;

public class Pizza {
    private final String dough;
    private final String sauce;
    private final String cheese;
    private final String toppings;
    private final boolean spicy;
    private final boolean stuffedCrust;

    private Pizza(PizzaBuilder builder){
        this.dough = builder.dough;
        this.sauce = builder.sauce;
        this.cheese = builder.cheese;
        this.toppings = builder.toppings;
        this.spicy = builder.spicy;
        this.stuffedCrust = builder.stuffedCrust;
    }
    public String getDough() { return dough; }
    public String getSauce() { return sauce; }
    public String getCheese() { return cheese; }
    public String getToppings() { return toppings; }
    public boolean isSpicy() { return spicy; }
    public boolean hasStuffedCrust() { return stuffedCrust; }

    @Override
    public String toString() {
        return String.format(
                "Pizza[dough=%s, sauce=%s, cheese=%s, toppings=%s, spicy=%s, stuffedCrust=%s]",
                dough, sauce, cheese, toppings, spicy, stuffedCrust
        );
    }

    public static class PizzaBuilder {
        private final String dough;
        private final String sauce;

        private String cheese = "mozzarella";
        private String toppings = "";
        private boolean spicy = false;
        private boolean stuffedCrust = false;

        public PizzaBuilder(String dough, String sauce) {
            this.dough = dough;
            this.sauce = sauce;
        }
        public PizzaBuilder cheese(String cheese) {
            this.cheese = cheese;
            return this;
        }
        public PizzaBuilder toppings(String toppings) {
            this.toppings = toppings;
            return this;
        }
        public PizzaBuilder spicy(boolean spicy) {
            this.spicy = spicy;
            return this;
        }
        public PizzaBuilder stuffedCrust(boolean stuffedCrust) {
            this.stuffedCrust = stuffedCrust;
            return this;
        }
        public Pizza build(){
            return new Pizza(this);
        }
    }
}
