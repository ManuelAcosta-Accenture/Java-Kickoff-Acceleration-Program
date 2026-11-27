public class BankTransferPayment extends Payment{

    public BankTransferPayment(double amount, String type) {
        super(amount, type);
    }

    @Override
    public void processPayment() {
        System.out.println("Pago procesado con Transferencia.\n");
    }
}