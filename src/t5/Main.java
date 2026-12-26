package t5;

public class Main {
    public static void main(String[] args) {
        Tesla tesla = new Tesla();
        BMW bmw = new BMW();
        tesla.startEngine();
        tesla.chargeBattery();
        bmw.startEngine();
    }
}