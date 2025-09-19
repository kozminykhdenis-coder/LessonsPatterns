package Adapter;

class SocketAdapter implements USASocket {
    private EuropeanSocket europeanSocket;

    public SocketAdapter(EuropeanSocket europeanSocket) {
        this.europeanSocket = europeanSocket;
    }

    @Override
    public void deliverPower() {
        System.out.println("Converting 220V to 110V");
        europeanSocket.supplyPower();
    }
}