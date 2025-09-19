package ChainResponsibility;

public class Main {
    public static void main(String[] args) {
        WhiteBlack whiteBlack = new WhiteBlack();
        Bright bright = new Bright();
        Sepia sepia = new Sepia();

        whiteBlack.setNextFilter(bright);
        bright.setNextFilter(sepia);

        whiteBlack.applyFilter("grayscale");
        whiteBlack.applyFilter("colorful");
        whiteBlack.applyFilter("vintage");
        whiteBlack.applyFilter("night");

    }
}
