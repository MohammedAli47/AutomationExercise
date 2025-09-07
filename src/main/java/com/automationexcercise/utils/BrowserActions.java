package com.automationexcercise.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class BrowserActions {
    private final WebDriver driver;
    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Navigate to URL: {url}")
    public void navigateToUrl(String url) {
        driver.get(url);
        if (Objects.equals(PropertiesUtils.getProperty("browserMaximize"), "true")) {
            driver.manage().window().maximize();
        }
        LogUtils.info("Navigated to URL: " + url);
    }

    @Step("Refresh the current page")
    public void refreshPage() {
        driver.navigate().refresh();
        LogUtils.info("Page refreshed");
    }

    @Step("Navigate back to the previous page")
    public void back() {
        driver.navigate().back();
        LogUtils.info("Navigated back to the previous page");
    }

    @Step("Navigate forward to the next page")
    public void forward() {
        driver.navigate().forward();
        LogUtils.info("Navigated forward to the next page");
    }

    @Step("Get the current page title")
    public String getPageTitle() {
        LogUtils.info("Current page title: " + driver.getTitle());
        return driver.getTitle();
    }

    @Step("Get the current URL")
    public String getCurrentUrl() {
        LogUtils.info("Current URL: " + driver.getCurrentUrl());
        return driver.getCurrentUrl();
    }

    @Step("Close the browser")
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            LogUtils.info("Browser closed");
        } else {
            LogUtils.warn("Driver is null, cannot close browser");
        }
    }
}
