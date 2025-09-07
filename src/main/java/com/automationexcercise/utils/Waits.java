package com.automationexcercise.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;

public class Waits {
    private final static long DEFAULT_TIMEOUT = 10, POLLING_INTERVAL = 500;
    private Waits() {
        // Private constructor to prevent instantiation
    }

    private static FluentWait<WebDriver> fluentWait(WebDriver driver) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT))
                .pollingEvery(Duration.ofMillis(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class)
                .ignoring(ElementClickInterceptedException.class);
    }

    public static WebElement waitForElementToBeVisible(WebDriver driver, By locator) {
        LogUtils.info("Waiting for element to be visible: " + locator);
        return fluentWait(driver)
                .until(dr -> {
                    WebElement element = dr.findElement(locator);
                    return element.isDisplayed() ? element : null;
                });
    }

    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator) {
        LogUtils.info("Waiting for element to be clickable: " + locator);
        return fluentWait(driver)
                .until(dr -> {
                    WebElement element = dr.findElement(locator);
                    return element.isEnabled() && element.isDisplayed() ? element : null;
                });
    }

    public static Boolean waitForElementToNotExist(WebDriver driver, By locator) {
        LogUtils.info("Waiting for element to not exist: " + locator);
        return fluentWait(driver).until(dr -> dr.findElements(locator).isEmpty());
    }
}
