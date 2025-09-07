package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage {
    private final DriverManager driverManager;

    private final By loginEmail = By.cssSelector("[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("[data-qa='login-password']");
    private final By loginButton = By.cssSelector("[data-qa='login-button']");
    private final By loginErrorMessage = By.xpath("//p[normalize-space() = 'Your email or password is incorrect!']");
    private final By loginTitle = By.cssSelector("div[class='login-form'] h2");
    private final By signUpUsername = By.cssSelector("[data-qa='signup-name']");
    private final By signUpEmail = By.cssSelector("[data-qa='signup-email']");
    private final By signUpButton = By.cssSelector("[data-qa='signup-button']");
    private final By signUpTitle = By.cssSelector("div[class='signup-form'] h2");
    private final By emailAlreadyExistsError = By.xpath("//p[normalize-space() = 'Email Address already exist!']");


    public LoginPage(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Step("Navigate to Login Page")
    public LoginPage navigateToLoginPage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("loginPageURL"));
        return this;
    }

    @Step("Enter Sign Up Username: {0}")
    public LoginPage enterSignUpUsername(String username) {
        driverManager.element().sendData(this.signUpUsername, username);
        return this;
    }

    @Step("Enter Sign Up Email: {0}")
    public LoginPage enterSignUpEmail(String email) {
        driverManager.element().sendData(this.signUpEmail, email);
        return this;
    }

    @Step("Click Sign Up Button")
    public LoginPage clickSignUpButton() {
        driverManager.element().clickElement(this.signUpButton);
        return this;
    }

    @Step("Enter Login Email: {0}")
    public LoginPage enterLoginEmail(String email) {
        driverManager.element().sendData(this.loginEmail, email);
        return this;
    }

    @Step("Enter Login Password: {0}")
    public LoginPage enterLoginPassword(String password) {
        driverManager.element().sendData(this.loginPassword, password);
        return this;
    }

    @Step("Click Login Button")
    public LoginPage clickLoginButton() {
        driverManager.element().clickElement(this.loginButton);
        return this;
    }



    @Step("Assert Login Page is displayed")
    public LoginPage assertLoginPageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(signUpTitle), "New User Signup!", "Sign Up Title is not displayed");
        driverManager.hardAssert().assertEquals(driverManager.element().getText(loginTitle), "Login to your account", "Login Title is not displayed");
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("loginPageURL"), "Login Page URL is incorrect");
        return this;
    }

    @Step("Assert Email doesn't Already Exist")
    public LoginPage assertEmailDoesntAlreadyExist() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementNotDisplayed(emailAlreadyExistsError), "Email Already Exists Error is displayed");
        return this;
    }

    @Step("Assert Email Already Exists")
    public LoginPage assertEmailAlreadyExists() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(emailAlreadyExistsError), "Email Already Exists Error is not displayed");
        return this;
    }

    @Step("Assert Login Error Message is not displayed")
    public LoginPage assertSuccessfulLogin() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementNotDisplayed(loginErrorMessage), "Login Error Message is displayed");
        return this;
    }

    @Step("Assert Login Error Message is displayed")
    public LoginPage assertUnsuccessfulLogin() {
        driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(loginErrorMessage), "Login Error Message is not displayed");
        return this;
    }
}
