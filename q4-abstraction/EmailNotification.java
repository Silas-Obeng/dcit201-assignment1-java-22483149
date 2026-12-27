// Name: Silas Obeng
// Student ID: 22483149
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public String getChannel() { return "Email"; }
    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');
        return at >= 0 && getRecipient().indexOf('.', at) > at;
    }
    @Override
    public double getCost() { return 0; }
    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}