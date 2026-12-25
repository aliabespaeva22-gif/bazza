public class Test1 {
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        check("long mileage", new Vehicle(3000000000L).getMileage() == 3000000000L);
        boolean rejected = false;
        try { new Vehicle(-5); } catch (IllegalArgumentException e) { rejected = true; }
        check("negative mileage rejected", rejected);
    }
}
