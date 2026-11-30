package NotificationsSystem;

import java.util.ArrayList;

public abstract class NotificationSystem {
    protected String channelType;
    protected ArrayList<String> notifications;
    public abstract void sendNotification(String notification);

    public String getChannelType() {
        return channelType;
    }
}
