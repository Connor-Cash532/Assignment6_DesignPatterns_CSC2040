package NotificationsSystem;

import java.util.ArrayList;

public abstract class NotificationDecorator extends NotificationSystem{
    public abstract String getAllSystemTypes();
    private NotificationDecorator type;

    public void removeDecorator(NotificationDecorator e){
        if(type == null){
            return;
        }
    }
}
