package NotificationsSystem;

import java.util.ArrayList;

public abstract class NotificationDecorator extends NotificationSystem{
    protected boolean isEnabled = true;
    public abstract String getChannelType();
    private NotificationDecorator type;

    public void removeDecorator(NotificationDecorator e){
        if(type == null){
            return;
        }
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }
}
