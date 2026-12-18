import java.util.List;

public class P12_NotificationDispatcher {
    static abstract class Notification {
        abstract void send(String recipient, String message);
    }

    static class EmailNotification extends Notification {
        @Override
        void send(String recipient, String message) {
            System.out.println("[EMAIL] To " + recipient + ": " + message);
        }
    }

    static class SmsNotification extends Notification {
        @Override
        void send(String recipient, String message) {
            System.out.println("[SMS] To " + recipient + ": " + message);
        }
    }

    static class PushNotification extends Notification {
        @Override
        void send(String recipient, String message) {
            System.out.println("[PUSH] To " + recipient + ": " + message);
        }
    }

    public static void main(String[] args) {
        List<Notification> channels = List.of(
                new EmailNotification(),
                new SmsNotification(),
                new PushNotification());
        for (Notification ch : channels) {
            ch.send("Achu", "Your interview slot is confirmed!");
        }
    }
}
