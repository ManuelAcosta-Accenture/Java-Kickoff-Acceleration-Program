import java.util.ArrayList;
import java.util.List;

public class ParkingLot implements ParkingService {

    private final List<ParkingSpot> spots;
    private final List<Ticket> activeTickets;
    private final List<Payment> payments;

    private int nextTicketId = 1;

    public ParkingLot(int spaces) {

        spots = new ArrayList<>();
        activeTickets = new ArrayList<>();
        payments = new ArrayList<>();

        for (int i = 1; i <= spaces; i++) {
            spots.add(new ParkingSpot(i));
        }
    }

    @Override
    public Ticket parkVehicle(Vehicle vehicle) {

        for (Ticket ticket : activeTickets) {
            if (ticket.getVehicle() == vehicle) {
                System.out.println("Vehicle already parked");
                return ticket;
            }
        }

        for (ParkingSpot spot : spots) {

            if (spot.isAvailable()) {

                spot.occupy(vehicle);

                Ticket ticket = new Ticket(
                        nextTicketId++,
                        vehicle,
                        spot
                );

                activeTickets.add(ticket);

                System.out.println(
                        vehicle.getModel() + " entered"
                );

                System.out.println(
                        "Ticket: " + ticket.getId()
                );

                System.out.println(
                        "Parking spot: " + spot.getId()
                );

                return ticket;
            }
        }

        System.out.println("Parking lot is full");

        return null;
    }

    @Override
    public Payment exitVehicle(Ticket ticket) {

        if (!activeTickets.contains(ticket)) {
            throw new IllegalArgumentException("Invalid ticket");
        }

        Payment payment = new Payment(ticket);

        payments.add(payment);

        System.out.println(
                ticket.getVehicle().getModel()
                        + " paid $" + payment.getAmount()
        );

        ticket.getSpot().release();

        activeTickets.remove(ticket);

        System.out.println("Parking spot " + ticket.getSpot().getId() + " released"
        );

        return payment;
    }

    public void showStatus() {

        int available = 0;

        for (ParkingSpot spot : spots) {
            if (spot.isAvailable()) {
                available++;
            }
        }

        double total = 0;

        for (Payment payment : payments) {
            total += payment.getAmount();
        }

        System.out.println("\n--- Parking Lot Status ---");

        System.out.println("Total spaces: " + spots.size());

        System.out.println("Available spaces: " + available);

        System.out.println(
                "Occupied spaces: " + (spots.size() - available)
        );

        System.out.println("Total: $" + total);

    }
}