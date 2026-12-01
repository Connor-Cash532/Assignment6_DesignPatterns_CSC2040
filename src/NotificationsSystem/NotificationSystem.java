package NotificationsSystem;

import java.util.ArrayList;

public abstract class NotificationSystem {
    protected String channelType;
    public abstract void sendNotification(String notification);

    public String getChannelType() {
        return channelType;
    }
}
