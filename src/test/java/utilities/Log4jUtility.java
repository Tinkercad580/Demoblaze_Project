package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jUtility {

    private static final Logger log = LogManager.getLogger(Log4jUtility.class);

    public static void info(String message) {
        log.info(message);
    }

    public static void pass(String message) {
        log.info("PASS ✅ " + message);
    }

    public static void fail(String message) {
        log.error("FAIL ❌ " + message);
    }

    public static void warn(String message) {
        log.warn("WARN ⚠️ " + message);
    }

    public static void error(String message) {
        log.error(message);
    }

    public static void startTest(String testName) {
        log.info("========================================");
        log.info("TEST STARTED: " + testName);
        log.info("========================================");
    }

    public static void endTest(String testName) {
        log.info("========================================");
        log.info("TEST ENDED:   " + testName);
        log.info("========================================");
    }
}