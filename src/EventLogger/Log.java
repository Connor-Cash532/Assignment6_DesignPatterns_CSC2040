package EventLogger;

import java.time.*;
public class Log {
    private String severityLevel;
    private Instant utcTimeStamp;
    private String logMessage;
    public Log(String sl, String logMessage){
        sl = sl.toUpperCase();
        severityLevel = sl;
        utcTimeStamp = Instant.now();
        this.logMessage = logMessage;
    }

    @Override
    public String toString() {
        return "Log{" +
                "\n\tSeverity Level='" + severityLevel + "\'" +
                ",\n\tLog Message='" + logMessage + "\'" +
                ",\n\tUTC Time Stamp=" + utcTimeStamp + "\n}";
    }
}
