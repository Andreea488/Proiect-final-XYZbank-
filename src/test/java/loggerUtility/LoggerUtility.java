package loggerUtility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility {

    private static Logger logger = LogManager.getLogger();

    public static void startTest(String testName) {
        logger.info(Thread.currentThread().getName() + "===== Execution started: " + testName + " =====");
    }

    public static void info(String message) {
        logger.info(Thread.currentThread().getName() + " " + message);
    }

    public static void finishTest(String testName) {
        logger.info(Thread.currentThread().getName() + "===== Execution finished: " + testName + " =====");
    }

}
