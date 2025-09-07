package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignUpPage {
    private final DriverManager driverManager;

    private final By signUpFormTitle = By.xpath("//b[normalize-space()='Enter Account Information']");
    private final By signUpPassword = By.id("password");
    private final By countryDropdown = By.id("country");
    private final By daysDropdown = By.id("days");
    private final By monthsDropdown = By.id("months");
    private final By yearsDropdown = By.id("years");
    private final By accountCreatedText = By.cssSelector("[data-qa='account-created'] b");
    private final By newsletterCheckbox = By.xpath("//label[@for='newsletter']");
    private final By receiveSpecialOffersCheckbox = By.xpath("//label[@for='optin']");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By companyName = By.id("company");
    private final By address = By.id("address1");
    private final By address2 = By.id("address2");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobileNumber = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("[data-qa='create-account']");

    public SignUpPage(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    public SignUpPage navigateToSignUpPage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("signupPageURL"));
        return this;
    }

    @Step("Select Radio Button for {0}")
    public SignUpPage selectGenderRadioButton(String gender) {
        driverManager.element().clickElement(By.id("id_gender" + (gender.equalsIgnoreCase("male") ? 1 : 2)));
        return this;
    }

    @Step("Enter Sign Up Password: {0}")
    public SignUpPage enterSignUpPassword(String password) {
        driverManager.element().sendData(this.signUpPassword, password);
        return this;
    }

    @Step("Select Birth Day: {0}, Month: {1}, Year: {2}")
    public SignUpPage selectBirthDay(String day, String month, String year) {
        driverManager.element().selectFromDropdown(daysDropdown, day);
        driverManager.element().selectFromDropdown(monthsDropdown, month);
        driverManager.element().selectFromDropdown(yearsDropdown, year);
        return this;
    }

    @Step("Select Newsletter Checkbox")
    public SignUpPage selectNewsletterCheckbox() {
        driverManager.element().clickElement(this.newsletterCheckbox);
        return this;
    }

    @Step("Select Receive Special Offers Checkbox")
    public SignUpPage selectReceiveSpecialOffersCheckbox() {
        driverManager.element().clickElement(this.receiveSpecialOffersCheckbox);
        return this;
    }

    @Step("Enter First Name: {0}")
    public SignUpPage enterFirstName(String firstName) {
        driverManager.element().sendData(this.firstName, firstName);
        return this;
    }

    @Step("Enter Last Name: {0}")
    public SignUpPage enterLastName(String lastName) {
        driverManager.element().sendData(this.lastName, lastName);
        return this;
    }

    @Step("Enter Company Name: {0}")
    public SignUpPage enterCompanyName(String company) {
        driverManager.element().sendData(this.companyName, company);
        return this;
    }

    @Step("Enter Address: {0}, Address2: {1}")
    public SignUpPage enterAddress(String address1, String address2) {
        driverManager.element().sendData(this.address, address1);
        driverManager.element().sendData(this.address2, address2);
        return this;
    }

    @Step("Select Country: {0}")
    public SignUpPage selectCountry(String country) {
        driverManager.element().selectFromDropdown(countryDropdown, country);
        return this;
    }

    @Step("Enter State: {0}")
    public SignUpPage enterState(String state) {
        driverManager.element().sendData(this.state, state);
        return this;
    }

    @Step("Enter City: {0}")
    public SignUpPage enterCity(String city) {
        driverManager.element().sendData(this.city, city);
        return this;
    }

    @Step("Enter Zipcode: {0}")
    public SignUpPage enterZipcode(String zipcode) {
        driverManager.element().sendData(this.zipcode, zipcode);
        return this;
    }

    @Step("Enter Mobile Number: {0}")
    public SignUpPage enterMobileNumber(String mobileNumber) {
        driverManager.element().sendData(this.mobileNumber, mobileNumber);
        return this;
    }

    @Step("Click Create Account Button")
    public SignUpPage clickCreateAccountButton() {
        driverManager.element().clickElement(this.createAccountButton);
        return this;
    }

    @Step("Assert Sign Up Page is displayed")
    public SignUpPage assertSignUpPageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(signUpFormTitle).toLowerCase(), "Enter Account Information".toLowerCase(), "Sign Up Form Title is not displayed");
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("signupPageURL"), "Sign Up Page URL is incorrect");
        return this;
    }

    @Step("Assert Account Creation is successful")
    public SignUpPage assertAccountCreationSuccess() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(accountCreatedText).toLowerCase(), "Account Created!".toLowerCase(), "Account creation was not successful");
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("accountCreatedPageURL"), "Account creation URL is incorrect");
        return this;
    }
}
