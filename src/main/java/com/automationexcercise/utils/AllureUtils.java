package com.automationexcercise.utils;

import io.qameta.allure.Allure;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class AllureUtils {
    public static final String ALLURE_RESULTS_PATH = "test-outputs/allure-results/";
    private AllureUtils() {
        // Private constructor to prevent instantiation
    }

    public static void attachLogsToAllureReport() {
        try {
            File logFile = FileUtils.getLastFileInFolder(new File(LogUtils.LOGS_PATH));
            assert logFile != null;
            Allure.addAttachment("Logs", Files.readString(Path.of(logFile.getPath())));
            LogUtils.info("Attached log file to Allure: " + logFile.getAbsolutePath());
        } catch (Exception e) {
            LogUtils.error("Failed to attach logs to Allure: " + e.getMessage());
        }
    }

    public static void attachScreenshotToAllureReport(String screenshotName) {
        try {
            File screenshotFile = new File(ScreenshotUtils.SCREENSHOTS_PATH + screenshotName + ".png");
            if (screenshotFile.exists()) {
                Allure.addAttachment("Screenshot: " + screenshotName, Files.newInputStream(Path.of(screenshotFile.getPath())));
                LogUtils.info("Attached screenshot to Allure: " + screenshotFile.getAbsolutePath());
            } else {
                LogUtils.warn("Screenshot file does not exist: " + screenshotFile.getAbsolutePath());
            }
        } catch (Exception e) {
            LogUtils.error("Failed to attach screenshot to Allure: " + e.getMessage());
        }
    }
}
