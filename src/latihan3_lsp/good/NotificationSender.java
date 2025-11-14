package latihan3_lsp.good;

/**
 * Good version: abstract class defining a clear contract.
 * send() must not throw, and returns true on success, false on failure.
 */
public abstract class NotificationSender {
    public abstract boolean send(String recipient, String message);
}
