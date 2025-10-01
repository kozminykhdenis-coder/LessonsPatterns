package Adapter;

public class AdapterExample {
    public static void main(String[] args) {
        EuropeanSocket europeanSocket = new EuropeanSocket();
        USASocket usaSocket = new SocketAdapter(europeanSocket);
        usaSocket.deliverPower();
        System.out.println("adapter)");
    }
}