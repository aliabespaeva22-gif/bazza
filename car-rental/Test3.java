public class Test3 {
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        Vehicle a = new Vehicle(100);
        a.inspectionPassed = false;
        check("no inspection - not rentable", !a.isRentable());
        Vehicle b = new Vehicle(100);
        b.insured = false;
        check("no insurance - not rentable", !b.isRentable());
        check("all conditions ok", new Vehicle(100).isRentable());
    }
}
