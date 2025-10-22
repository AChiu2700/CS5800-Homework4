package Bridge;

public class NotificationChannel {
    void sendNotification(String message) {
    }
}

class EmailChannel extends NotificationChannel {
    @Override
    void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSChannel extends NotificationChannel {
    @Override
    void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushChannel extends NotificationChannel {
    @Override
    void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}
