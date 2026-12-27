package AssignmentDay13.Set1;
interface Notifier {

    void sendNotification(String message);

    default void showStatus() {
        System.out.println("Notification service is active");
    }

    static boolean isValidMessage(String message) {
        return message != null && !message.isBlank();
    }
}

class EmailNotifier implements Notifier {

    @Override
    public void sendNotification(String message) {

        if (!Notifier.isValidMessage(message)) {
            System.out.println("Invalid email notification");
            return;
        }

        System.out.println("Email sent: " + message);
    }
}

class SmsNotifier implements Notifier {

    @Override
    public void sendNotification(String message) {

        if (!Notifier.isValidMessage(message)) {
        System.out.println("Invalid SMS notification");
        return;
        }

        System.out.println("SMS sent: " + message);
    }
}

@FunctionalInterface
interface CustomerAction {
    void perform(Customer customer);
}