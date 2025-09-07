package com.automationexcercise.assertions;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssertions extends SoftAssert {
    private final WebDriver driver;
    public static SoftAssertions softAssertion;

    public SoftAssertions(WebDriver driver) {
        this.driver = driver;
        softAssertion = new SoftAssertions(driver);
    }

    public void assertTrue(boolean condition, String message) {
        softAssertion.assertTrue(condition, message);
    }

    public void assertFalse(boolean condition, String message) {
        softAssertion.assertFalse(condition, message);
    }

    public void assertEquals(Object actual, Object expected, String message) {
        softAssertion.assertEquals(actual, expected, message);
    }

    public void assertNotEquals(Object actual, Object expected, String message) {
        softAssertion.assertNotEquals(actual, expected, message);
    }

    public void assertPageURL(String message) {
        softAssertion.assertEquals(driver.getCurrentUrl(), message);
    }
    public void assertPageTitle(String message) {
        softAssertion.assertEquals(driver.getTitle(), message);
    }

    @Step("Custom soft assertion")
    public static void softAssertAll() {
        try {
            softAssertion.assertAll();
        } catch (Throwable e) {
            System.out.println("Soft assertion failed: " + e.getMessage());
            throw e; // Re-throw the exception to fail the test
        }
    }
}
