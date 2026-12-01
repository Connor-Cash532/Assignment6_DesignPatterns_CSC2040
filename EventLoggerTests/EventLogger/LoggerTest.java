package EventLogger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {
    //Tests user story 4, user story 5, user story 8, user story 9
    //User story 4 is tested by log message to console
    //User story 5 is tested by logging the message to a file
    //User story 8 is tested by switching the log destination
    //User story 9 is shown by the output of the logs
    @Test
    void testAddLog(){
        Log c = new Log("LOW", "LOGMESSAGELOGEXAMPLE");
        Logger logr = Logger.getInstance();
        logr.logMessage(c);
        logr.setLogOutputDestination("FILE");
        logr.logMessage(c);
    }

    //Tests user story 11
    @Test
    void testAddNewMethod(){
        Log c = new Log("LOW", "LOGMESSAGELOGEXAMPLE");
        Logger logr = Logger.getInstance();
        logr.addOutputMethod("GENIE", logArg -> writeLogToConsole2(logArg));
        logr.setLogOutputDestination("GENIE");
        logr.logMessage(c);
    }

    void writeLogToConsole2(Log c){
        System.out.println("HELLO");
        System.out.println(c);
    }

    //Tests User Story 1
    @Test
    public void testSingletonBehavior(){
        Log c = new Log("LOW", "LOGMESSAGELOGEXAMPLE");
        Logger logr = Logger.getInstance();
        logr.logMessage(c);
        Log d = new Log("HIGH", "LOGMESSAGELOGEXAMPLE2");
        Logger otherInstance = Logger.getInstance();
        otherInstance.logMessage(d);
        System.out.println(otherInstance.getLogHistory());
    }
}