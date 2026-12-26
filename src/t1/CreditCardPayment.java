package t1;
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Kredit kartı ilə ödənildi: " + amount + " AZN");
    }
}
