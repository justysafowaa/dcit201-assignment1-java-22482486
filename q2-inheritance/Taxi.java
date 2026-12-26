public class Taxi extends Vehicle {
    private double flagFall;

    public Taxi(String registrationNumber, String make, int capacity, double baseFare, double flagFall) {
        super(registrationNumber, make, capacity, baseFare);
        this.flagFall = flagFall;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return flagFall + super.calculateFare(distanceKm);
    }
}