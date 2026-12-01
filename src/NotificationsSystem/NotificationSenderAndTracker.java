package NotificationsSystem;

import java.util.ArrayList;

public class NotificationSenderAndTracker {
    protected ArrayList<String> notificationHistory;
    public ArrayList<String> getNotifications() {
        return notificationHistory;
    }

    private NotificationSystem notifSystem;
    public NotificationSenderAndTracker(){
        notificationHistory = new ArrayList<>();
        notifSystem = new BasicNotifications();
    }

    public NotificationSystem getNotifSystem() {
        return notifSystem;
    }

    public void sendNotification(String notification){
        notifSystem.sendNotification(notification);
        notificationHistory.add("Notification: " + notification + "\nWas sent on Channels: " + notifSystem.getChannelType());
    }

    public void addDecorator(NotificationDecorator d){
        notifSystem = d;
    }
}
