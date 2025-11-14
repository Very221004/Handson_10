package latihan3_lsp.good;

public class EmailSender extends NotificationSender {

    @Override
    public boolean send(String recipient, String message) {
        System.out.println("[EmailSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
