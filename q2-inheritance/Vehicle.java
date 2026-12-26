// Name: Justina Safowaa
// Student ID: 22482486
// Question: 2 (Inheritance)

public class Vehicle {
    private final String registrationNumber;
    private String make;
    private int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, String make, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.length() == 0) {
            throw new IllegalArgumentException("Registration number cannot be empty.");
        }
        if (make == null || make.length() == 0) {
            throw new IllegalArgumentException("Make cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }

        this.registrationNumber = registrationNumber;
        this.make = make;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public double calculateFare(double distanceKm) {
        return baseFare * distanceKm;
    }
}