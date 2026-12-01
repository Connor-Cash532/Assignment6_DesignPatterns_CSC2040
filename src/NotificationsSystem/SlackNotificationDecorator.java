package NotificationsSystem;
import java.util.ArrayList;

public class SlackNotificationDecorator extends NotificationDecorator{
    private NotificationSystem toBeDecorated;

    private String slackAccount;
    public SlackNotificationDecorator(NotificationSystem notificationSystem, String slackAccount){
        this.toBeDecorated = notificationSystem;
        this.slackAccount = slackAccount;
    }

    @Override
    public void sendNotification(String notification) {
        toBeDecorated.sendNotification(notification);
        System.out.println();
        System.out.println("Slack Direct Message sent to: " + slackAccount);
        System.out.println("Notification: " + notification);
    }

    @Override
    public String getChannelType() {
        return toBeDecorated.getChannelType() + " and slack notifications";
    }
}
