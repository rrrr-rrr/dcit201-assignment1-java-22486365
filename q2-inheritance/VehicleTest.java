// Gyimah Richard
// Student ID: 22486365
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Legon"),
            new Taxi("GT-2345-24", 10.0, true),
            new IntercityBus("AS-3456-24", 45, 15.0, "Campus Express"),
            new VipBus("GE-4567-24", 35, 20.0, "VIP Express", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}