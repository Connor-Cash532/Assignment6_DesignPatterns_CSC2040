package EventLogger;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class Logger {
    public static Logger uniqueInstance;

    private HashSet<Log> archivedLogs = new HashSet<>();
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
        archiveLogsPeriodically();
        System.out.println(c);
    }

    public void writeLogToFile(Log c){
        logHistory.add(c);

        try {
            FileWriter myWriter = new FileWriter("systemLOGS.log");
            myWriter.write(c.toString());
            myWriter.close();
            logHistory.add(c);
            archiveLogsPeriodically();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void archiveLogsPeriodically(){
        if(logHistory.size() % 10 == 0){ // Need to make 10 a constant or member attribute
            for(int i = 0; i < logHistory.size(); i++){
                if(!archivedLogs.contains(logHistory.get(i))){
                    writeToFile(logHistory.get(i), "archivedLOGS.log");
                    archivedLogs.add(logHistory.get(i));
                }
            }
        }
    }

    public void archiveLogsImmediate(){
        for(int i = 0; i < logHistory.size(); i++){
            if(!archivedLogs.contains(logHistory.get(i))){
                writeToFile(logHistory.get(i), "archivedLOGS.log");
                archivedLogs.add(logHistory.get(i));
            }
        }
    }

    private static void writeToFile(Log c, String fileName){
        try {
            FileWriter myWriter = new FileWriter(fileName);
            myWriter.write(c.toString());
            myWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
