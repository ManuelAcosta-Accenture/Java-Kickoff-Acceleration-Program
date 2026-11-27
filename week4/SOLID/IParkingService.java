public interface ParkingService {

    Ticket parkVehicle(Vehicle vehicle);

    Payment exitVehicle(Ticket ticket);
}