package latihan1_srp.good;

public class MessageValidator {
    public void validate(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("[Validator] Message cannot be null or empty!");
        }
        System.out.println("[Validator] Message validated successfully");
    }
}
