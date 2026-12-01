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

    /**
     * Method generates File and Console as possible outputDestinations
     * Type of Consumer<Log> allows for the methods writeLogToFile, writeLogToConsole
     * to be called from the HashMap.
     * @return HashMap<String, Consumer<Log>>
     */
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

    /**
     * Implements the dynamic switching of logger destinations by checking
     * the possible log output destinations in the outputMethods hashmap
     * @param logOutputDestination
     */
    public void setLogOutputDestination(String logOutputDestination) {
        if(outputMethods.containsKey(logOutputDestination.toUpperCase()))
            this.logOutputDestination = logOutputDestination;
        else
            System.out.println("ERROR: Not a possible log destination");
    }

    /**
     * Implements the extensibility of the logger system by allowing the user to pass in a void
     * method like writeLogToConsole as an argument then add it to the possible output destinations.
     *
     * Functional programming is definitely overkill and the singleton pattern most likely provides the
     * extensibility desired, but these methods using Functional Programming is most likely the last time
     * I will get to use them. Since I think they are neat, I am keeping the implementation.
     * @param newOutputDestination
     * @param newLoggerMethod
     */
    public void addOutputMethod(String newOutputDestination, Consumer<Log> newLoggerMethod){
        if(!outputMethods.containsKey(newOutputDestination)){
            outputMethods.put(newOutputDestination, logArg -> {logHistory.add(logArg);
                newLoggerMethod.accept(logArg);
                archiveLogsPeriodically();
            });
        }
    }

    /**
     * Uses outputMethods map to log a message based on the set logOutputDestination.
     * @param c
     */
    public void logMessage(Log c){
        outputMethods.get(logOutputDestination).accept(c);
    }

    /**
     * Implement user story 1, since only 1 instance can be created.
     * If the uniqueInstance member data is not null then it will be returned, guaranteeing
     * that the only instance is uniqueInstance. The method is also synchronous to prevent
     * the conditional branching scenario we discussed in class where two instances can get created.
     * @return
     */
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

    /**
     * Implements user story 7 by archiving logs every tenth log to a log file.
     */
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
    /**
     * Implements user story 7 by allowing the archiving of logs immediately.
     */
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
