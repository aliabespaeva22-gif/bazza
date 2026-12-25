public class FuelCalculator {
    public static int cost(FuelType fuel, int km) {
        switch (fuel) {
            case PETROL: return km * 20;
            case DIESEL: return km * 18;
            case ELECTRIC: return km * 7;
            default: throw new IllegalArgumentException("unknown fuel");
        }
    }
}
