// Name: Justina Safowaa
// Student ID: 22482486
// Question: 1 (Encapsulation)

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;

    public MoMoWallet(String ownerName, String phoneNumber, String pin, double initialBalance) {
        if (ownerName == null || ownerName.length() == 0) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must start with 0 and be 10 digits.");
        }
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = initialBalance;
        this.withdrawnToday = 0.0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public double getBalance() {

        return balance;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0.");
        }
        balance = balance + amount;
    }

    public boolean withdraw(double amount, String pinAttempt) {
        if (pinAttempt == null || !pin.equals(pinAttempt)) {
            throw new IllegalArgumentException("Invalid PIN.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
        }
        if (balance == 0 || amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        return true;
    }
}