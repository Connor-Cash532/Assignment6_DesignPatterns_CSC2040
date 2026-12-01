package NotificationsSystem;

import NotificationsSystem.NotificationDecorator;
import NotificationsSystem.NotificationSystem;

import java.util.ArrayList;

public class SMSNotificationDecorator extends NotificationDecorator{
    private NotificationSystem toBeDecorated;

    private String phoneNumber;
    public SMSNotificationDecorator(NotificationSystem notificationSystem, String phoneNumber){
        this.toBeDecorated = notificationSystem;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendNotification(String notification) {
        toBeDecorated.sendNotification(notification);

        if(!isEnabled)
            return;

        System.out.println();
        System.out.println("SMS message sent to phone number: " + phoneNumber);
        System.out.println("Notification: " + notification);
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getChannelType() {
        if(!isEnabled)
            return toBeDecorated.getChannelType();
        return toBeDecorated.getChannelType() + " and sms notifications";
    }
}