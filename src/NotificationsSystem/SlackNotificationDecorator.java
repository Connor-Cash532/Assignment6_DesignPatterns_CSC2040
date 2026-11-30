package NotificationsSystem;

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
    public String getAllSystemTypes() {
        return toBeDecorated.getChannelType() + " and slack notifications";
    }
}
