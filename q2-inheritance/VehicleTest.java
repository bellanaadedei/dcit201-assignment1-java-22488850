// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 2 - Inheritance (VehicleTest)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-5678-23", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-4321-24", 5.00, true),
            new Taxi("GE-1111-22", 5.00, false),
            new IntercityBus("AS-9090-23", 60, 20.00, "OA Travel"),
            new VipBus("GN-2468-24", 45, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        System.out.println("Fares for a " + km + " km trip");
        for (Vehicle v : fleet) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare: GHS %.2f%n", v.calculateFare(km));
        }
    }
}
