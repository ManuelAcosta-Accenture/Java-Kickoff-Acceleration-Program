public class Ticket {

    private final int id;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final double fee;

    public Ticket(int id, Vehicle vehicle,
                  ParkingSpot spot) {

        this.id = id;
        this.vehicle = vehicle;
        this.spot = spot;
        this.fee = vehicle.getFee();
    }

    public int getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public double getFee() {
        return fee;
    }
}