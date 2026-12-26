package t7;

public class Duck implements Swimmable, Flyable {


    static void main() {
        Duck duck = new Duck();
        duck.move();
    }

    @Override
    public void move() {
        Swimmable.super.move();
    }
}