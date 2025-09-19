package Proxy;

public class ProxyImage implements Image {

    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
        System.out.println("Прокси создан для: " + filename);
    }
    @Override
    public void display() {

        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
    @Override
    public String getFileName() {
        return filename;
    }

    public boolean isLoaded() {
        return realImage != null;
    }
}

