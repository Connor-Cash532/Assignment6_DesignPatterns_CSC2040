package EventLogger;

public class Log {
    private String severityLevel;

    private Log(String sl){
        sl = sl.toUpperCase();
        severityLevel = sl;
    }

}
