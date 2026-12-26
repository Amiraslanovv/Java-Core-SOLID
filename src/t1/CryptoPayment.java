package t1;

public class CryptoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Kripto ile odenis edildi: " + amount + " AZN");
    }
}
