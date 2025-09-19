package Proxy;

public class Main {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        System.out.println("\nПрокси созданы, но реальные изображения еще не загружены!");
        System.out.println("Изображение 1 загружено: " + ((ProxyImage)image1).isLoaded());
        System.out.println("Изображение 2 загружено: " + ((ProxyImage)image2).isLoaded());

        System.out.println("\n--- Первый показ изображения 1 ---");
        image1.display(); // Загрузка и показ

        System.out.println("\n--- Первый показ изображения 2 ---");
        image2.display(); // Загрузка и показ

        System.out.println("\n--- Второй показ изображения 1 ---");
        image1.display(); // Только показ (без загрузки)

        System.out.println("\n--- Проверка состояния ---");
        System.out.println("Изображение 1 загружено: " + ((ProxyImage)image1).isLoaded());
        System.out.println("Изображение 2 загружено: " + ((ProxyImage)image2).isLoaded());
    }
}

