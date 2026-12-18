
import java.time.LocalDate;

public class Notification {

    private String notificationID;
    private String message;
    private LocalDate notificationDate;
    private String status;
    private boolean sent;

    public Notification(String notificationID, String message,
                        LocalDate notificationDate, String status) {

        if (notificationID == null || notificationID.trim().isEmpty()) {
            throw new IllegalArgumentException("Notification ID is required.");
        }

        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Notification message is required.");
        }

        if (notificationDate == null) {
            throw new IllegalArgumentException("Notification date is required.");
        }

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Notification status is required.");
        }

        this.notificationID = notificationID;
        this.message = message;
        this.notificationDate = notificationDate;
        this.status = status;
        this.sent = false;
    }

    public void sendNotification() {

        if (sent) {
            System.out.println("Notification has already been sent.");
            return;
        }

        System.out.println("Notification: " + message);

        status = "SENT";
        sent = true;
    }

    public String getStatus() {
        return status;
    }

    public boolean isSent() {
        return sent;
    }
}
