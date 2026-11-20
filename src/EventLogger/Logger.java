package EventLogger;

public class Logger {
    public static Logger uniqueInstance;

    private Logger(){

    }

    public static synchronized Logger getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new Logger();
        }
        return uniqueInstance;
    }
}
