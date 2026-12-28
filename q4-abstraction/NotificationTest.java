// Gyimah Richard
// Student ID: 22486365
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {
 Notification test = new Notification("0241234567", "Test");
        NotificationService service = new NotificationService();
       
        service.add(new SmsNotification("0241234567", "Lab starts at 9 AM."));

        service.add(new EmailNotification("student@example.com",
                "Assignment deadline reminder."));

        service.add(new PushNotification("tok_12345678",
                "New faculty notice."));

        service.add(new SmsNotification("1234567890",
                "Invalid phone number."));

        service.add(new EmailNotification("invalid.example",
                "Invalid email address."));

        service.add(new PushNotification("tok_123",
                "Invalid device token."));

        String longMessage = "A".repeat(161);

        service.add(new SmsNotification("0559876543", longMessage));

        double total = service.sendAll();

        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\nScheduled notifications:");

        service.scheduleAll("2026-12-29 09:00");
    }
}