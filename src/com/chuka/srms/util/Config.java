package com.chuka.srms.util;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = new FileInputStream("config.properties")) {
            props.load(in);
            System.out.println("Loaded config.properties successfully.");
        } catch (Exception e) {
            System.err.println("Could not load config.properties from project root. Using defaults.");
        }
    }

    private Config() {}

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }

    public static String getMode() {
        return get("mode", "FILE").trim().toUpperCase();
    }

    public static String getDbUrl() {
        return get("db.url", "jdbc:mysql://localhost:3306/chuka_university_db?useSSL=false&serverTimezone=UTC");
    }

    public static String getDbUser() {
        return get("db.user", "root");
    }

    public static String getDbPassword() {
        return get("db.password", "");
    }
}