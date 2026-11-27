public class Truck extends Vehicle {

    public Truck(String model, String color,
                 ParkingService parkingLot) {

        super(model, color, parkingLot);
    }

    @Override
    public double getFee() {
        return 200;
    }
}