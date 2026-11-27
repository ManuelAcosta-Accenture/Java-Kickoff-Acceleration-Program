public class CreditCardPayment extends Payment
{
    public CreditCardPayment(double amount, String type) {
        super(amount, type);
    }

    @Override
    public void processPayment() {
        System.out.println("Pago procesado con Tarjeta de Crédito.\n");
    }

}