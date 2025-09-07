package com.automationexcercise.utils;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Collection;
import java.util.Properties;

public class PropertiesUtils {
    public static final String PROPERTIES_FILE_PATH = "src/main/resources/";
    private PropertiesUtils() {
        // Private constructor to prevent instantiation
    }

    public static Properties loadProperties() {
        Properties properties = new Properties();
        Collection<File> propertiesFilesList = FileUtils.listFiles(new File(PROPERTIES_FILE_PATH), new String[]{"properties"}, true);
        for (File propertiesFile : propertiesFilesList) {
            try {
                properties.load(FileUtils.openInputStream(propertiesFile));
                LogUtils.info("Loaded properties from file: " + propertiesFile.getAbsolutePath());
            } catch (Exception e) {
                LogUtils.error("Failed to load properties from file: " + propertiesFile.getAbsolutePath() + " - " + e.getMessage());
            }
        }
        System.getProperties().putAll(properties);
        return properties;
    }

    public static String getProperty(String key) {
        try {
            return System.getProperty(key);
        } catch (Exception e) {
            LogUtils.error("Failed to get property for key: " + key + " - " + e.getMessage());
            return null;
        }
    }
}
