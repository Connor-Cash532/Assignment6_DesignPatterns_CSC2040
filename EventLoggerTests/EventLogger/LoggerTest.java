package EventLogger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {
    @Test
    void testAddLog(){
        Log c = new Log("LOW", "LOGMESSAGELOGEXAMPLE");
        Logger logr = Logger.getInstance();
        logr.logMessage(c);
        logr.setLogOutputDestination("FILE");
        logr.logMessage(c);
    }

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
}