public class Motorcycle extends Vehicle {

    public Motorcycle(String model, String color,
                      ParkingService parkingLot) {

        super(model, color, parkingLot);
    }

    @Override
    public double getFee() {
        return 50;
    }
}