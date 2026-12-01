package NotificationsSystem;

public class CustomNotificationDecorator extends NotificationDecorator{
    private String customSystemID;
    private String recieverID;
    private NotificationSystem toBeDecorated;
    public CustomNotificationDecorator(NotificationSystem notificationSystem, String customSystemID, String recieverID){
        this.toBeDecorated = notificationSystem;
        this.customSystemID = customSystemID;
        this.recieverID = recieverID;
    }

    @Override
    public void sendNotification(String notification) {
        toBeDecorated.sendNotification(notification);

        if(!isEnabled)
            return;

        System.out.println();
        System.out.println("Custom Notification");
        if(customSystemID != null)
            System.out.println("Notification sent to the custom system: " + customSystemID);
        if(recieverID != null)
            System.out.println("Listed recipient: " + recieverID);

        System.out.println("Notification: " + notification);
    }

    @Override
    public String getChannelType() {
        if(!isEnabled)
            return toBeDecorated.getChannelType();
        return toBeDecorated.getChannelType() + " and custom notifications";
    }
}

