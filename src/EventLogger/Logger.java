package EventLogger;

import java.io.FileWriter;
import java.io.IOException;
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

    public void writeLogToFile(Log c){
        logHistory.add(c);

        try {
            FileWriter myWriter = new FileWriter("systemLOGS.log");
            myWriter.write(c.toString());
            myWriter.close();
            logHistory.add(c);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
