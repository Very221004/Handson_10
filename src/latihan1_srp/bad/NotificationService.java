package latihan1_srp.bad;

import java.time.Instant;

public class NotificationService {
    public void sendNotification(String message, String type, String recipient) {
        if (message == null || message.trim().isEmpty()) {
            System.out.println("Message cannot be null or empty!");
            return;
        }

        String formatted = message.toUpperCase() + " [SENT AT: " + Instant.now().getEpochSecond() + "]";

        if (type.equalsIgnoreCase("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + formatted);
        } else if (type.equalsIgnoreCase("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + formatted);
        }

        System.out.println("LOG: Notification sent - Type: " + type);
        System.out.println("DB: Saving notification record...");
    }
}

