// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 4 - Abstraction (SmsNotification)

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160
    @Override
    public double getCost() {
        int parts = (int) Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
