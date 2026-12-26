public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int blocks = (length == 0) ? 1 : (length + 159) / 160;
        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + getRecipient() + " at " + dateTime;
    }
}