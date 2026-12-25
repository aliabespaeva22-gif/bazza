public class Vehicle {
    private long mileage;

    boolean available = true;
    boolean inspectionPassed = true;
    boolean insured = true;

    public Vehicle(long mileage) {
        this.mileage = mileage;

        // validation
        if (mileage <= 0) {
            throw new IllegalArgumentException("mileage must be positive");
        }
    }

    public long getMileage() {
        return mileage;
    }

    public void setMileage(long mileage) {
        this.mileage = mileage;
    }

    public boolean isRentable() {
        return available && inspectionPassed && insured;
    }
}
