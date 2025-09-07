package com.automationexcercise.utils;

import com.automationexcercise.drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import java.io.File;

public class ScreenshotUtils {
    public static final String SCREENSHOTS_PATH = "test-outputs/screenshots/";
    private ScreenshotUtils() {
        // Private constructor to prevent instantiation
    }

    public static void takeScreenshot(String screenshotName) {
        try {
            FileUtils.copyFile(
                    ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE),
                    new File(SCREENSHOTS_PATH + screenshotName + ".png")
            );
            AllureUtils.attachScreenshotToAllureReport(screenshotName);
            LogUtils.info("Screenshot taken: " + SCREENSHOTS_PATH + screenshotName + ".png");
        } catch (Exception e) {
            LogUtils.error("Failed to take screenshot: " + e.getMessage());
            throw new RuntimeException("Failed to take screenshot", e);
        }
    }
}
