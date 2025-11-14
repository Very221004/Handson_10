package latihan3_lsp.bad;

/**
 * Bad/legacy parent class used in the "bad" example.
 * Method send returns boolean to indicate success/failure.
 */
public class NotificationSender {
    // Contract (poorly documented in legacy code): returns true on success
    public boolean send(String recipient, String message) {
        System.out.println("[BadNotificationSender] Sending to " + recipient + ": " + message);
        return true;
    }
}
