public class Car extends Vehicle {

    public Car(String model, String color, ParkingService parkingLot) {

        super(model, color, parkingLot);
    }

    @Override
    public double getFee() {
        return 100;
    }
}