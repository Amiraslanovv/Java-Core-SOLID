package t5;

public class BMW extends Vehicle {

    public BMW() {
        super("BMW");
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " is starting engine");
    }
}
