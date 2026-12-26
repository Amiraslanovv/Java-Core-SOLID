package t1;
class PayPalPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("PayPal ilə ödənildi: " + amount + " AZN");
    }
}



