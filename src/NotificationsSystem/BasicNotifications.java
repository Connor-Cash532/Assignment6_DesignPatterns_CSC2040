package NotificationsSystem;

public class BasicNotifications extends NotificationSystem{
    public void notificationFunctionality(){
        for(String s : super.notifications){
            System.out.println(s);
        }
    }
}
