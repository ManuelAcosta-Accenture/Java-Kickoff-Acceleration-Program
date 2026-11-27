public class Payment {

    private final Ticket ticket;
    private final double amount;

    public Payment(Ticket ticket) {
        this.ticket = ticket;
        this.amount = ticket.getFee();
    }

    public Ticket getTicket() {
        return ticket;
    }

    public double getAmount() {
        return amount;
    }
}