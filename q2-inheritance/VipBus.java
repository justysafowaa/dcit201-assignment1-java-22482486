public class VipBus extends IntercityBus {
    private boolean hasWiFi;

    public VipBus(String registrationNumber, String make, int capacity, double baseFare, boolean hasLuggageBay, boolean hasWiFi) {
        super(registrationNumber, make, capacity, baseFare, hasLuggageBay);
        this.hasWiFi = hasWiFi;
    }

    @Override
    public double calculateFare(double distanceKm) {
        double fare = super.calculateFare(distanceKm);
        if (hasWiFi) {
            fare = fare + 5.0;
        }
        return fare;
    }
}