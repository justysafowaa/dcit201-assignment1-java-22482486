public class Trotro extends Vehicle {
    private String routeName;

    public Trotro(String registrationNumber, String make, int capacity, double baseFare, String routeName) {
        super(registrationNumber, make, capacity, baseFare);
        this.routeName = routeName;
    }

    public String getRouteName() {
        return routeName;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return super.calculateFare(distanceKm) + 2.0;
    }
}
