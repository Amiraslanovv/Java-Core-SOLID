package t7;

public interface Swimmable {
    default void move() {
        System.out.println("Swimming");
    }
}