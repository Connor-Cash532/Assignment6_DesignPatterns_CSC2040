package NotificationsSystem;

public class BasicNotifications extends NotificationSystem{
    public void sendNotification(String notification){
        for(String s : super.notifications){
            System.out.println(s);
        }
    }
}
