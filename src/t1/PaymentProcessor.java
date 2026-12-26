package t1;

class PaymentProcessor {
    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    static void main() {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment(new PayPalPayment(),129);
        paymentProcessor.processPayment(new CreditCardPayment(), 236.77);
        paymentProcessor.processPayment(new CryptoPayment(),2949);
    }
}
