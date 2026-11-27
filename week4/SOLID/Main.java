public class Main {

        public static void main(String[] args) {

                ParkingLot parkingLot = new ParkingLot(20);

                Vehicle car = new Car(
                        "ABC-123", "Red", parkingLot
                );

                Vehicle truck = new Truck(
                        "TRK-456", "Blue", parkingLot
                );

                Vehicle motorcycle = new Motorcycle(
                        "MOT-789", "Yellow", parkingLot
                );


                parkingLot.showStatus();
                
                car.accessParkingLot();
                truck.accessParkingLot();
                motorcycle.accessParkingLot();

                parkingLot.showStatus();

                car.exitParkingLot();
                truck.exitParkingLot();
                motorcycle.exitParkingLot();

                parkingLot.showStatus();
        }
}