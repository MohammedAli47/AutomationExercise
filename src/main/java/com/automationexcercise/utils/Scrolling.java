package com.automationexcercise.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Scrolling {
    private Scrolling() {
        // Private constructor to prevent instantiation
    }

    @Step("Scroll to the top of the page")
    public static void scrollToTop(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        LogUtils.info("Scrolled to the top of the page.");
    }

    @Step("Scroll to the bottom of the page")
    public static void scrollToBottom(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        LogUtils.info("Scrolled to the bottom of the page.");
    }

    @Step("Scroll to the element: {locator}")
    public static void scrollToElement(WebDriver driver, By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(locator));
        LogUtils.info("Scrolled to the element: " + locator);
    }
}
