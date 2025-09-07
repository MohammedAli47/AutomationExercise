package com.automationexcercise.drivers;

import com.automationexcercise.assertions.HardAssertions;
import com.automationexcercise.assertions.SoftAssertions;
import com.automationexcercise.utils.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public DriverManager() {
        String browserName = PropertiesUtils.getProperty("browserType");
        assert browserName != null;
        LogUtils.info("Started DriverManager with browser: " + browserName);
        setDriver(ThreadGuard.protect(BrowserFactory.getBrowser(browserName)));
        LogUtils.info("WebDriver instance created for browser: " + browserName);
    }

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            LogUtils.error("WebDriver is not initialized. Please call createInstance() first.");
            throw new IllegalStateException("WebDriver is not initialized. Please call createInstance() first.");
        } else {
            return driverThreadLocal.get();
        }
    }

    public void setDriver(WebDriver driver) {
        if (driver == null) {
            LogUtils.error("WebDriver cannot be null.");
            throw new IllegalArgumentException("WebDriver cannot be null.");
        } else {
            driverThreadLocal.set(driver);
        }
    }

    public ElementActions element() {
        return new ElementActions(getDriver());
    }
    public BrowserActions browser() {
        return new BrowserActions(getDriver());
    }
    //soft assertions
    public HardAssertions hardAssert() {
        return new HardAssertions(getDriver());
    }
    // hard assertions
    public SoftAssertions softAssert() {
        return new SoftAssertions(getDriver());
    }

    public void quitDriver() {
        getDriver().quit();
    }
}
