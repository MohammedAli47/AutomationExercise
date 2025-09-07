package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;

public class TestCasesPage {
    private final DriverManager driverManager;

    public TestCasesPage(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Step("Navigate to Contact Us Page")
    public TestCasesPage navigateToTestCasesPage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("testCasesPageURL"));
        return this;
    }

    @Step("Assert Test Cases Page is displayed")
    public TestCasesPage assertTestCasesPageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("testCasesPageURL"), "Test Cases Page is not displayed");
        return this;
    }
}
