package NotificationsSystem;

public class BasicNotifications extends NotificationSystem{
    public BasicNotifications(){
        this.channelType = "Basic Notification System";
    }
    public void sendNotification(String notification){
        System.out.println(channelType);
        System.out.println(notification);
    }
}
