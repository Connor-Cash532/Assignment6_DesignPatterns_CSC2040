package EventLogger;

import java.util.*;
import java.io.*;
import java.util.function.Consumer;
import java.util.function.Function;

public class Logger {
    public static Logger uniqueInstance;

    private HashSet<Log> archivedLogs = new HashSet<>();
    private ArrayList<Log> logHistory;
    private String logOutputDestination;
    private HashMap<String, Consumer<Log>> outputMethods;

    private HashMap<String, Consumer<Log>> generateOutputMethods(){
        HashMap<String, Consumer<Log>> tempSet = new HashMap<>();
        tempSet.put("FILE", logArg -> writeLogToFile(logArg));
        tempSet.put("CONSOLE", logArg -> writeLogToConsole(logArg));
        return tempSet;
    }
    private Logger(){
        logOutputDestination = "CONSOLE";
        outputMethods = generateOutputMethods();
        logHistory = new ArrayList<>();
    }

    public void setLogOutputDestination(String logOutputDestination) {
        if(outputMethods.containsKey(logOutputDestination.toUpperCase()))
            this.logOutputDestination = logOutputDestination;
        else
            System.out.println("ERROR: Not a possible log destination");
    }

    public void addOutputMethod(String newOutputDestination, Consumer<Log> newLoggerMethod){
        if(!outputMethods.containsKey(newOutputDestination)){
            outputMethods.put(newOutputDestination, logArg -> {logHistory.add(logArg);
                newLoggerMethod.accept(logArg);
                archiveLogsPeriodically();
            });
        }
    }
    public void logMessage(Log c){
        outputMethods.get(logOutputDestination).accept(c);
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

    private void writeLogToConsole(Log c){
        logHistory.add(c);
        archiveLogsPeriodically();
        System.out.println(c);
    }

    private void writeLogToFile(Log c){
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
