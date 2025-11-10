package latihan1_srp.good;

import java.time.Instant;

public class MessageFormatter {
    public String format(String message) {
        String formatted = message.toUpperCase() + " [SENT AT: " + Instant.now().getEpochSecond() + "]";
        System.out.println("[Formatter] Message formatted: " + formatted);
        return formatted;
    }
}
