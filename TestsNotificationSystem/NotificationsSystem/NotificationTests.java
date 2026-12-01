package NotificationsSystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationTests {
    @Test
    public void testBasicNotification(){
        NotificationSystem b1 = new BasicNotifications();
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testSMSNotification(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new SMSNotificationDecorator(b1, "809-345-9875");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testEmailNotification(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new EmailNotificationDecorator(b1, "sudoku@aol.com");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testSlackNotifications(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new SlackNotificationDecorator(b1, "slack_user-999");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testCustomPreferences(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new SMSNotificationDecorator(b1, "809-345-9875");
        b1 = new SlackNotificationDecorator(b1, "slack_user-999");
        b1.sendNotification("Example Notification");
    }

}