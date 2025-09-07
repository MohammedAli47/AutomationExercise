package com.automationexcercise.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.log.Log;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.Select;

public class ElementActions {
    private final WebDriver driver;
    public ElementActions(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Send data to element: {locator} with value: {data}")
    public void sendData(By locator, String data) {
        if(Waits.waitForElementToBeVisible(driver, locator) != null) {
            Scrolling.scrollToElement(driver, locator);
            driver.findElement(locator).sendKeys(data);
            LogUtils.info("Data sent to element: " + locator + " with value: " + data);
        } else {
            LogUtils.error("Element not found: " + locator);
            throw new RuntimeException("Element not found: " + locator);
        }
    }

    @Step("Click on element: {locator}")
    public void clickElement(By locator) {
        if(Waits.waitForElementToBeClickable(driver, locator) != null) {
            Scrolling.scrollToElement(driver, locator);
            driver.findElement(locator).click();
            LogUtils.info("Clicked on element: " + locator);
        } else {
            LogUtils.error("Element not clickable: " + locator);
            throw new RuntimeException("Element not clickable: " + locator);
        }
    }

    @Step("Getting text from element: {locator}")
    public String getText(By locator) {
        if(Waits.waitForElementToBeVisible(driver, locator) != null) {
            Scrolling.scrollToElement(driver, locator);
            LogUtils.info("Getting text from element: " + locator);
            return driver.findElement(locator).getText();
        } else {
            LogUtils.error("Element not found: " + locator);
            throw new RuntimeException("Element not found: " + locator);
        }
    }

    @Step("Select option by value: {value} from dropdown: {locator}")
    public void selectFromDropdown(By locator, String value) {
        if(Waits.waitForElementToBeVisible(driver, locator) != null) {
            Scrolling.scrollToElement(driver, locator);
            new Select(driver.findElement(locator)).selectByVisibleText(value);
            LogUtils.info("Selected option by value: " + value + " from dropdown: " + locator);
        } else {
            LogUtils.error("Dropdown not found: " + locator);
            throw new RuntimeException("Dropdown not found: " + locator);
        }
    }

    @Step("Check if element is displayed: {locator}")
    public boolean isElementDisplayed(By locator) {
        if (Waits.waitForElementToBeVisible(driver, locator) != null) {
            LogUtils.info("Element is displayed: " + locator);
            return true;
        } else {
            LogUtils.error("Element is not displayed: " + locator);
            throw new RuntimeException("Element is not displayed: " + locator);
        }
    }

    @Step("Waiting for an element that doesn't exist: {locator}")
    public boolean isElementNotDisplayed(By locator) {
        if (Waits.waitForElementToNotExist(driver, locator)) {
            LogUtils.info("Element does not exist: " + locator);
        } else {
            LogUtils.error("Element still exists: " + locator);
            throw new RuntimeException("Element still exists: " + locator);
        }
        return true;
    }

    @Step("Locating a web element {secondaryLocator} above: {mainLocator}")
    public By locateElementAbove(By mainLocator, By secondaryLocator) {
        if (Waits.waitForElementToBeVisible(driver, mainLocator) != null) {
            Scrolling.scrollToElement(driver, mainLocator);
            LogUtils.info("Locating element " + secondaryLocator + " above: " + mainLocator);
            return RelativeLocator.with(secondaryLocator).above(mainLocator);
        } else {
            LogUtils.error("Element not found: " + secondaryLocator);
            throw new RuntimeException("Element not found: " + secondaryLocator);
        }
    }

    @Step("Locating a web element {secondaryLocator} below: {mainLocator}")
    public By locateElementBelow(By mainLocator, By secondaryLocator) {
        if (Waits.waitForElementToBeVisible(driver, mainLocator) != null) {
            Scrolling.scrollToElement(driver, mainLocator);
            LogUtils.info("Locating element " + secondaryLocator + " below: " + mainLocator);
            return RelativeLocator.with(secondaryLocator).below(mainLocator);
        } else {
            LogUtils.error("Element not found: " + secondaryLocator);
            throw new RuntimeException("Element not found: " + secondaryLocator);
        }
    }
}
