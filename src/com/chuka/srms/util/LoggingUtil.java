package com.chuka.srms.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.*;

public final class LoggingUtil {
    private static final Logger LOGGER = Logger.getLogger("com.chuka.srms");

    static {
        try {
            Path logDir = Paths.get("logs");
            Files.createDirectories(logDir);
            Path logFile = logDir.resolve("srms.log");

            FileHandler fh = new FileHandler(logFile.toString(), true);
            fh.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fh);
            LOGGER.setLevel(Level.INFO);
        } catch (IOException e) {
            System.err.println("Could not initialize file logging: " + e.getMessage());
        }
    }

    private LoggingUtil() {}

    public static Logger getLogger() {
        return LOGGER;
    }

    public static void info(String message) {
        LOGGER.info(message);
    }

    public static void warning(String message) {
        LOGGER.warning(message);
    }

    public static void severe(String message) {
        LOGGER.severe(message);
    }

    public static void severe(String message, Throwable t) {
        LOGGER.log(Level.SEVERE, message, t);
    }
}