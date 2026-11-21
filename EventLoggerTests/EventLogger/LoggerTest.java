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
}