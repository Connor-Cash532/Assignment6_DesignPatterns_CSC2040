package EventLogger;

import java.time.*;
public class Log {
    private String severityLevel;
    private Instant utcTimeStamp;
    public Log(String sl){
        sl = sl.toUpperCase();
        severityLevel = sl;
        utcTimeStamp = Instant.now();
    }

}
