
void main(){

    int opc;
    double balance = 500;
    while (true){
        IO.println("--- Saldo: "+balance+" ---");
        opc = Integer.parseInt(IO.readln("\n1. Pagar con Paypal\n2. Pagar con Tarjeta de Crédito \n3. Pagar con Transferencia\n4. Salir\nElija una opcion:\n"));

        if(opc == 4){
            IO.println("Saliendo...");
            break;
        }

        balance = choosePayment(opc, balance);
    }
}

private double choosePayment(int opc, double balance){
    Payment payment;
    double amount = Double.parseDouble(IO.readln("Cantidad a pagar: "));

    balance = switch (opc) {
        //Paypal
        case 1 -> {
            payment = new PayPalPayment(amount,"Paypal");
            payment.processPayment();
            yield payment.pay(balance);
        }
        //Tarjeta de Crédito
        case 2 ->{
            payment = new CreditCardPayment(amount,"Credit Card");
            payment.processPayment();
            yield payment.pay(balance);
        }
        //Transferencia de Banco
        case 3 ->{
            payment = new BankTransferPayment(amount,"Bank Transfer");
            payment.processPayment();
            yield payment.pay(balance);
        }
        default -> balance;
    };

    return balance;
}