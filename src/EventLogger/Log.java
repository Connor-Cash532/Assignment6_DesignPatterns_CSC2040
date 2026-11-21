package EventLogger;

public class Log {
    private String severityLevel;

    public Log(String sl){
        sl = sl.toUpperCase();
        severityLevel = sl;
    }

}
