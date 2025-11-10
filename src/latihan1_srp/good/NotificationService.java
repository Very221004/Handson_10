package latihan1_srp.good;

public class NotificationService {
    private MessageValidator validator;
    private MessageFormatter formatter;
    private EmailSender emailSender;
    private SmsSender smsSender;
    private NotificationLogger logger;
    private NotificationRepository repository;

    public NotificationService(
            MessageValidator validator,
            MessageFormatter formatter,
            EmailSender emailSender,
            SmsSender smsSender,
            NotificationLogger logger,
            NotificationRepository repository
    ) {
        this.validator = validator;
        this.formatter = formatter;
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.logger = logger;
        this.repository = repository;
    }

    public void sendNotification(String message, String type, String recipient) {
        validator.validate(message);
        String formattedMessage = formatter.format(message);

        if (type.equalsIgnoreCase("EMAIL")) {
            emailSender.send(recipient, formattedMessage);
        } else if (type.equalsIgnoreCase("SMS")) {
            smsSender.send(recipient, formattedMessage);
        } else {
            System.out.println("[NotificationService] Unknown notification type: " + type);
            return;
        }

        logger.log(type, recipient);
        repository.save(type, recipient, formattedMessage);
    }
}
