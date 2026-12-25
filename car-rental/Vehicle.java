public class Vehicle {
    private int mileage;

    boolean available = true;
    boolean inspectionPassed = true;
    boolean insured = true;

    public Vehicle(int mileage) {
        this.mileage = mileage;

        // validation
        if (mileage <= 0) {
            throw new IllegalArgumentException("mileage must be positive");
        }
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public boolean isRentable() {
        return available;
    }
}
