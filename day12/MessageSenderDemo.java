
interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class NotificationService {
    private final MessageSender sender;

    NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.send(message);
    }
}

public class MessageSenderDemo {
    public static void main(String[] args) {

        MessageSender email = new EmailSender();
        NotificationService emailService =
                new NotificationService(email);

        emailService.notifyUser("Hello! This is an email.");

        MessageSender sms = new SmsSender();
        NotificationService smsService =
                new NotificationService(sms);

        smsService.notifyUser("Hello! This is an SMS.");
    }
}
