public class Test4 {
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        check("petrol", FuelCalculator.cost(FuelType.PETROL, 100) == 2000);
        check("diesel", FuelCalculator.cost(FuelType.DIESEL, 100) == 1800);
        check("electric", FuelCalculator.cost(FuelType.ELECTRIC, 100) == 700);
    }
}
