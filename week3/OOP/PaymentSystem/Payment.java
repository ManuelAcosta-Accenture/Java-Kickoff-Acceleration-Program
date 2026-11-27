public class Payment implements PaymentProcessor {

    protected double amount;
    protected String type;

    public Payment(double amount, String type){
        this.amount = amount;
        this.type = type;
    }

    protected double pay(double balance){
        if(this.amount > balance || this.amount <= 0){
            System.out.println("Cantidad inválida de pago\n");
            return balance;
        }
        return balance - this.amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Este print no deberia de verse");
    }
}