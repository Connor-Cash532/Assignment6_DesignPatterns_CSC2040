package NotificationsSystem;

import java.util.ArrayList;

public class NotificationSenderAndTracker {
    protected ArrayList<String> notificationHistory;
    protected ArrayList<NotificationDecorator> addedDecorators;
    public ArrayList<String> getNotifications() {
        return notificationHistory;
    }

    private NotificationSystem notifSystem;
    public NotificationSenderAndTracker(){
        addedDecorators = new ArrayList<>();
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
        addedDecorators.add(d);
        notifSystem = d;
    }

    public void disableChannel(NotificationDecorator d){
        for(int i = 0; i < addedDecorators.size(); i++) {
            NotificationDecorator nd = addedDecorators.get(i);
            if (d.getClass().equals(nd.getClass()))
                addedDecorators.get(i).setEnabled(false);
        }
    }

    public void enableChannel(NotificationDecorator d){
        for(int i = 0; i < addedDecorators.size(); i++) {
            NotificationDecorator nd = addedDecorators.get(i);
            if (d.getClass().equals(nd.getClass()))
                addedDecorators.get(i).setEnabled(true);
        }
    }
}
