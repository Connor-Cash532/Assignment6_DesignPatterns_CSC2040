package NotificationsSystem;

import java.util.ArrayList;

public class EmailNotificationDecorator extends NotificationDecorator{
    private NotificationSystem toBeDecorated;

    private String email;
    public EmailNotificationDecorator(NotificationSystem notificationSystem, String email){
        this.toBeDecorated = notificationSystem;
        this.email = email;
    }

    @Override
    public void sendNotification(String notification) {
        toBeDecorated.sendNotification(notification);
        System.out.println();
        System.out.println("Email sent to: " + email);
        System.out.println("Notification: " + notification);
    }

    @Override
    public String getChannelType() {
        return toBeDecorated.getChannelType() + " and email notifications";
    }
}
