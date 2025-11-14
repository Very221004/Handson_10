package latihan3_lsp.bad;

/**
 * This subclass intentionally violates LSP by throwing an unexpected exception
 * when send() is called — used to demonstrate the violation.
 */
public class ReadOnlySender extends NotificationSender {

    @Override
    public boolean send(String recipient, String message) {
        // Violates the expectation of the parent (should return boolean)
        // but throws an unchecked exception instead — this is the LSP violation.
        throw new UnsupportedOperationException("This sender is read-only!");
    }
}
