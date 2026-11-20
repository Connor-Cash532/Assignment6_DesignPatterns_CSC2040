package EventLogger;

import java.util.ArrayList;

public class Logger {
    public static Logger uniqueInstance;

    private ArrayList<Log> logHistory;
    private Logger(){
        logHistory = new ArrayList<>();
    }

    public static synchronized Logger getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new Logger();
        }
        return uniqueInstance;
    }

    public ArrayList<Log> getLogHistory() {
        return logHistory;
    }

    public void writeLogToConsole(Log c){
        logHistory.add(c);
        System.out.println(c);
    }
}
