public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Dear students, please note that the end-of-semester examination timetable "
                + "has been published on the faculty portal. Kindly verify your venue and reporting time "
                + "at least 24 hours before your paper.";

        service.add(new SmsNotification("0244123456", longSms));
        service.add(new SmsNotification("12345", "Invalid SMS test"));
        service.add(new EmailNotification("student@ug.edu.gh", "Registration deadline is Friday at 5pm."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New lecture slides uploaded for DCIT."));

        double totalCost = service.sendAll();
        System.out.println("Total Cost: GHS " + String.format("%.2f", totalCost));

        System.out.println(" Scheduling ");
        service.scheduleAll("2026-12-28 08:00");
    }
}
