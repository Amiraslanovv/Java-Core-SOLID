package t7;

public interface Flyable {
    default void move() {
        System.out.println("Flying");
    }
}