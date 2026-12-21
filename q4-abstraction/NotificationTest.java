// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 4 - Abstraction (NotificationTest)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longText = "Dear students, the end of semester examinations will begin on Monday at 8:00 AM. "
                + "Please check your index numbers and venues on the portal, bring your student ID card, "
                + "and arrive at least thirty minutes early. Good luck to everyone!";   // > 160 characters

        service.add(new SmsNotification("0241234567", "Lecture moved to LT2."));
        service.add(new SmsNotification("0241234567", longText));
        service.add(new SmsNotification("12345", "Invalid phone number."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been graded."));
        service.add(new EmailNotification("no-at-sign.com", "Invalid email."));
        service.add(new PushNotification("tok_abcdef123456", "New notice on the portal."));
        service.add(new PushNotification("tok_short", "Token too short."));

        System.out.println("Long SMS length: " + longText.length() + " characters");
        System.out.println("\nsendAll");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\nscheduleAll");
        int scheduled = service.scheduleAll("2026-12-21 08:00");
        System.out.println("Scheduled " + scheduled + " notifications (push notifications are not schedulable).");
    }
}
