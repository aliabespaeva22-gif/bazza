public class Test2 {
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle(100);
        RentalService s = new RentalService();
        s.rent(v);
        check("rented", !v.isRentable());
        s.giveBack(v, 250);
        check("returned", v.isRentable() && v.getMileage() == 250);
    }
}
