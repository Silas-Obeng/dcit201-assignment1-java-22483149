// Name: Silas Obeng
// Student ID: 22483149
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, the end of semester examination timetable has been released. "
                + "Please check the faculty notice board, confirm your venues and dates, "
                + "and report any clashes to the office before Friday.";

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your course registration is now open."));
        service.add(new PushNotification("tok_abc12345", "New grades posted."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}