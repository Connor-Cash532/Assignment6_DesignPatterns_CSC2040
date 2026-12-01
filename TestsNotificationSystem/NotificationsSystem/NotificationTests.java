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

    @Test
    public void testCustomChannel(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new CustomNotificationDecorator(b1, "What's App", "Matt Reeves");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoReceiver(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new CustomNotificationDecorator(b1, "What's App", null);
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoSystemIDAndNoReceiver(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new CustomNotificationDecorator(b1, null, null);
        b1.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoSystemID(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new CustomNotificationDecorator(b1, null, "Matt");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void sendNotificationSimultaneously(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new SMSNotificationDecorator(b1, "999-1819-1919");
        b1 = new EmailNotificationDecorator(b1, "goggle@myspace.com");
        b1 = new SlackNotificationDecorator(b1, "SLACKaccountYE");
        b1.sendNotification("Example Notification");
    }

    @Test
    public void reusableNotificationChannels(){
        NotificationSystem b1 = new BasicNotifications();
        b1 = new SMSNotificationDecorator(b1, "999-1819-1919");
        b1 = new SMSNotificationDecorator(b1, "773-1234-4132");
        b1.sendNotification("Example Notification");
    }
}