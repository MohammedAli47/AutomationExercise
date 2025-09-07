package com.automationexcercise.assertions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HardAssertions {
    private final WebDriver driver;
    public HardAssertions(WebDriver driver) {
        this.driver = driver;
    }

    public void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    public void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    public void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public void assertNotEquals(Object actual, Object expected, String message) {
        Assert.assertNotEquals(actual, expected, message);
    }

    public void assertPageURL(String message) {
        Assert.assertEquals(driver.getCurrentUrl(), message);
    }

    public void assertPageTitle(String message) {
        Assert.assertEquals(driver.getTitle(), message);
    }
}
