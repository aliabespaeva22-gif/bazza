public class RentalService {
    public void rent(Vehicle vehicle) {
        if (!vehicle.isRentable()) {
            throw new IllegalStateException("vehicle is not rentable");
        }
        vehicle.available = false;
    }

    public void giveBack(Vehicle vehicle, long newMileage) {
        if (vehicle.available) {
            throw new IllegalStateException("vehicle was not rented");
        }
        if (newMileage < vehicle.getMileage()) {
            throw new IllegalArgumentException("mileage cannot decrease");
        }
        vehicle.setMileage(newMileage);
        vehicle.available = true;
    }
}
