public class VehicleTest {
    public static void main(String[] args) {
        Trotro trotro = new Trotro("GR-1024-24", "Toyota", 15, 1.5, "Circle - Madina");
        Taxi taxi = new Taxi("GW-8841-23", "Hyundai", 4, 2.0, 5.0);
        IntercityBus bus = new IntercityBus("GT-5510-24", "Yutong", 45, 1.2, true);
        VipBus vip = new VipBus("GT-9901-25", "Marcopolo", 38, 1.8, true, true);

        System.out.println("Trotro (" + trotro.getRegistrationNumber() + ") fare: " + trotro.calculateFare(10));
        System.out.println("Taxi (" + taxi.getRegistrationNumber() + ") fare: " + taxi.calculateFare(10));
        System.out.println("IntercityBus (" + bus.getRegistrationNumber() + ") fare: " + bus.calculateFare(10));
        System.out.println("VipBus (" + vip.getRegistrationNumber() + ") fare: " + vip.calculateFare(10));
    }
}

