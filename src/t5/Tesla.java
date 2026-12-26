package t5;

public class Tesla extends Vehicle implements Electric {

    public Tesla() {
        super("Tesla");
    }

    @Override
    public void chargeBattery() {
        System.out.println(brand + " is charging battery");
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " is started.");
    }
}
