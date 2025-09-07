package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage {
    private final DriverManager driverManager;

    private final By homeButton = By.xpath("//a[normalize-space()='Home']");
    private final By productsButton = By.xpath("//a[@href='/products']");
    private final By cartButton = By.xpath("//a[normalize-space()='Cart'");
    private final By signupLoginButton = By.xpath("//a[normalize-space()='Signup / Login']");
    private final By logoutButton = By.xpath("//a[normalize-space()='Logout']");
    private final By testCasesButton = By.xpath("//a[normalize-space()='Test Cases']");
    private final By apiTestingButton = By.xpath("//a[normalize-space()='API Testing']");
    private final By videoTutorialsButton = By.xpath("//a[normalize-space()='Video Tutorials']");
    private final By contactUsButton = By.xpath("//a[normalize-space()='Contact us']");
    private final By deleteAccountButton = By.xpath("//a[normalize-space()='Delete Account']");
    private final By accountDeletedText = By.cssSelector("[data-qa='account-deleted'] b");
    private final By loggedInAsText = By.xpath("//li[10]//a[1]");
    private final By subscriptionText = By.xpath("//h2[normalize-space()='Subscription']");
    private final By subscriptionTextInput = By.cssSelector("#susbscribe_email");
    private final By subscriptionButton = By.cssSelector("#subscribe");
    private final By subscriptionSuccessText = By.xpath("//div[@class='alert-success alert']");

    public HomePage(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Step("Navigate to Home Page")
    public HomePage navigateToHomePage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("homePageURL"));
        return this;
    }

    @Step("Click on Home Button")
    public HomePage clickHomeButton() {
        driverManager.element().clickElement(this.homeButton);
        return this;
    }

    @Step("Click on Products Button")
    public HomePage clickProductsButton() {
        driverManager.element().clickElement(this.productsButton);
        return this;
    }

    @Step("Click on Signup/Login Button")
    public HomePage clickSignupLoginButton() {
        driverManager.element().clickElement(this.signupLoginButton);
        return this;
    }

    @Step("Click on Logout Button")
    public HomePage clickLogoutButton() {
        driverManager.element().clickElement(this.logoutButton);
        return this;
    }

    @Step("Click on Test Cases Button")
    public HomePage clickTestCasesButton() {
        driverManager.element().clickElement(this.testCasesButton);
        return this;
    }

    @Step("Click on API Testing Button")
    public HomePage clickApiTestingButton() {
        driverManager.element().clickElement(this.apiTestingButton);
        return this;
    }

    @Step("Click on Video Tutorials Button")
    public HomePage clickVideoTutorialsButton() {
        driverManager.element().clickElement(this.videoTutorialsButton);
        return this;
    }

    @Step("Click on Contact Us Button")
    public HomePage clickContactUsButton() {
        driverManager.element().clickElement(this.contactUsButton);
        return this;
    }

    @Step("Click on Cart Button")
    public HomePage clickCartButton() {
        driverManager.element().clickElement(this.cartButton);
        return this;
    }

    @Step("Click on Delete Account Button")
    public HomePage clickDeleteAccountButton() {
        driverManager.element().clickElement(this.deleteAccountButton);
        return this;
    }

    @Step("Enter Subscription Email")
    public HomePage enterSubscriptionEmail(String email) {
        driverManager.element().sendData(subscriptionTextInput, email);
        driverManager.element().clickElement(subscriptionButton);
        return this;
    }

    @Step("Assert Successful Login with username: {0}")
    public HomePage assertSuccessfulLogin(String username) {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(loggedInAsText), "Logged in as " + username, "Login was not successful");
        return this;
    }

    @Step("Assert Home Page is displayed")
    public HomePage assertHomePageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("homePageURL"), "Home Page URL is incorrect");
        return this;
    }

    @Step("Assert Successful Account Deletion")
    public HomePage assertSuccessfulAccountDeletion() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(accountDeletedText).toLowerCase(), "Account Deleted!".toLowerCase(), "Account deletion was not successful");
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("deleteAccountURL"), "Account deletion was not successful");
        return this;
    }

    @Step("Assert Successful Logout")
    public HomePage assertSuccessfulLogout() {
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("loginPageURL"), "Logout was not successful");
        driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(signupLoginButton), "Logout was not successful, Signup/Login button is not displayed");
        return this;
    }

    @Step("Assert Subscription Text is displayed")
    public HomePage assertSubscriptionTextIsDisplayed() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(subscriptionText), "Subscription text is not displayed");
        return this;
    }

    @Step("Assert Subscription Success Text is displayed")
    public HomePage assertSubscriptionSuccess() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(subscriptionSuccessText), "Subscription success text is not displayed");
        return this;
    }
}
