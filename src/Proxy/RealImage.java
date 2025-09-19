package Proxy;

public class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Загрузка файла...");
        try {
            Thread.sleep(2000); // Имитация долгой загрузки
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Файл загружен!");
    }

    @Override
    public void display() {
        System.out.println("Показ изображения: " + fileName);
    }

    @Override
    public String getFileName() {
        return fileName;
    }
}
