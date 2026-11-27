public abstract class Vehicle {

    private final String model;
    private final String color;
    private final ParkingService parkingLot;

    private Ticket ticket;

    public Vehicle(String model, String color,
                   ParkingService parkingLot) {

        this.model = model;
        this.color = color;
        this.parkingLot = parkingLot;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public abstract double getFee();

    public void accessParkingLot() {

        if (ticket != null) {
            System.out.println("Vehicle already parked");
            return;
        }

        ticket = parkingLot.parkVehicle(this);
    }

    public void exitParkingLot() {

        if (ticket == null) {
            System.out.println("Vehicle is not parked");
            return;
        }

        parkingLot.exitVehicle(ticket);

        ticket = null;
    }
}