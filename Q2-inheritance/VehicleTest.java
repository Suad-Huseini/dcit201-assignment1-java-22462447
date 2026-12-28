// Name: <Suad Huseini> | ID: <22462447> | Question 1: Inheritance
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4411-23", 5.0, true),
            new IntercityBus("AS-9012-22", 45, 20.0, "STC"),
            new VipBus("GT-7788-24", 40, 25.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("20 km Fare: GHS %.2f%n%n", v.calculateFare(20.0));
        }
    }
}