package NotificationsSystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationTests {
    @Test
    public void testBasicNotification(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testSMSNotification(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "809-345-9875"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testEmailNotification(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new EmailNotificationDecorator(systemSender.getNotifSystem(), "sudoku@aol.com"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testSlackNotifications(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new SlackNotificationDecorator(systemSender.getNotifSystem(), "slack_user-999"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testCustomPreferences(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "809-345-9875"));
        systemSender.addDecorator(new SlackNotificationDecorator(systemSender.getNotifSystem(), "slack_user-999"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannel(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new CustomNotificationDecorator(systemSender.getNotifSystem(), "What's App", "Matt Reeves"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoReceiver(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new CustomNotificationDecorator(systemSender.getNotifSystem(), "What's App", null));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoSystemIDAndNoReceiver(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new CustomNotificationDecorator(systemSender.getNotifSystem(), null, null));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void testCustomChannelNoSystemID(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new CustomNotificationDecorator(systemSender.getNotifSystem(), null, "Matt"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void sendNotificationSimultaneously(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.addDecorator(new EmailNotificationDecorator(systemSender.getNotifSystem(), "goggle@myspace.com"));
        systemSender.addDecorator(new SlackNotificationDecorator(systemSender.getNotifSystem(), "SLACKaccountYE"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void reusableNotificationChannels(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();
        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "773-1234-4132"));
        systemSender.sendNotification("Example Notification");
    }

    @Test
    public void trackHistory(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();

        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.sendNotification("Example Notification");
        System.out.println(systemSender.getNotifications());

        systemSender.addDecorator(new EmailNotificationDecorator(systemSender.getNotifSystem(), "tim@aol.com"));
        systemSender.sendNotification("Example Notification2");
        System.out.println(systemSender.getNotifications());
    }

    @Test
    public void disableChannel(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();

        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.sendNotification("Example Notification");

        systemSender.disableChannel(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));

        systemSender.sendNotification("Example Notification2");
    }

    @Test
    public void enableChannel(){
        NotificationSenderAndTracker systemSender = new NotificationSenderAndTracker();

        systemSender.addDecorator(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.sendNotification("Example Notification");

        systemSender.disableChannel(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));

        systemSender.sendNotification("Example Notification2");
        systemSender.enableChannel(new SMSNotificationDecorator(systemSender.getNotifSystem(), "999-1819-1919"));
        systemSender.sendNotification("Example Notification3");

    }
}