public class ParkingSpot {

    private final int id;
    private Vehicle vehicle;

    public ParkingSpot(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public void occupy(Vehicle vehicle) {

        if (!isAvailable()) {
            throw new IllegalStateException("Spot occupied");
        }

        this.vehicle = vehicle;
    }

    public void release() {
        vehicle = null;
    }
}