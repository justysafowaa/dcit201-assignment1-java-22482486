public class IntercityBus extends Vehicle {
    private boolean hasLuggageBay;

    public IntercityBus(String registrationNumber, String make, int capacity, double baseFare, boolean hasLuggageBay) {
        super(registrationNumber, make, capacity, baseFare);
        this.hasLuggageBay = hasLuggageBay;
    }

    @Override
    public double calculateFare(double distanceKm) {
        double fare = super.calculateFare(distanceKm);
        if (hasLuggageBay) {
            fare = fare + 10.0;
        }
        return fare;
    }
}



