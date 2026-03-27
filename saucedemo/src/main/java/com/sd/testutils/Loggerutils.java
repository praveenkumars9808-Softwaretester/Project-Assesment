package com.sd.testutils;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Loggerutils {

    private static Logger logger;

    // Get Logger for a class
    public static Logger getLogger(Class<?> clazz) {
        logger = LogManager.getLogger(clazz);
        return logger;
    }

    // Info log
    public static void info(String message) {
        logger.info(message);
        
    }

    // Error log
    public static void error(String message) {
        logger.error(message);
    }

    // Debug log
    public static void debug(String message) {
        logger.debug(message);
    }
}