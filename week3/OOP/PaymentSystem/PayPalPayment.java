public class PayPalPayment extends Payment{

    public PayPalPayment(double amount, String type) {
        super(amount, type);
    }

    @Override
    public void processPayment() {
        System.out.println("Pago procesado con Paypal.\n");
    }
}