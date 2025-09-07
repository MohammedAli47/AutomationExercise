package com.automationexcercise.tests;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.listeners.TestNGListeners;
import com.automationexcercise.pages.*;
import com.automationexcercise.utils.*;
import org.testng.annotations.*;

@Listeners(TestNGListeners.class)
public class E2E {
    private DriverManager driver;
    private JsonUtils testData;

    @Test
    public void TC01_Registration() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickSignupLoginButton();
        new LoginPage(driver)
                .assertLoginPageIsDisplayed()
                .enterSignUpUsername(testData.getStringJsonData("login-credentials.username"))
                .enterSignUpEmail(testData.getStringJsonData("login-credentials.email"))
                .clickSignUpButton()
                .assertEmailDoesntAlreadyExist();
        new SignUpPage(driver)
                .assertSignUpPageIsDisplayed()
                .selectGenderRadioButton("male")
                .enterSignUpPassword(testData.getStringJsonData("login-credentials.password"))
                .selectBirthDay(
                        testData.getStringJsonData("signup-credentials.birthDateDay"),
                        testData.getStringJsonData("signup-credentials.birthDateMonth"),
                        testData.getStringJsonData("signup-credentials.birthDateYear")
                )
                .selectNewsletterCheckbox()
                .selectReceiveSpecialOffersCheckbox()
                .enterFirstName(testData.getStringJsonData("signup-credentials.firstName"))
                .enterLastName(testData.getStringJsonData("signup-credentials.lastName"))
                .enterCompanyName(testData.getStringJsonData("signup-credentials.company"))
                .enterAddress(
                        testData.getStringJsonData("signup-credentials.address1"),
                        testData.getStringJsonData("signup-credentials.address2")
                )
                .selectCountry(testData.getStringJsonData("signup-credentials.country"))
                .enterState(testData.getStringJsonData("signup-credentials.state"))
                .enterCity(testData.getStringJsonData("signup-credentials.city"))
                .enterZipcode(testData.getStringJsonData("signup-credentials.zipCode"))
                .enterMobileNumber(testData.getStringJsonData("signup-credentials.phoneNumber"))
                .clickCreateAccountButton()
                .assertAccountCreationSuccess();
    }

    @Test
    public void TC02_Logout() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed();
        new LoginPage(driver)
                .assertLoginPageIsDisplayed()
                .enterLoginEmail(testData.getStringJsonData("login-credentials.email"))
                .enterLoginPassword(testData.getStringJsonData("login-credentials.password"))
                .clickLoginButton()
                .assertSuccessfulLogin();
        new HomePage(driver)
                .assertSuccessfulLogin(testData.getStringJsonData("login-credentials.username"))
                .clickLogoutButton()
                .assertSuccessfulLogout();
    }

    @Test
    public void TC03_LoginWithCorrectEmailAndPassword() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickSignupLoginButton();
        new LoginPage(driver)
                .assertLoginPageIsDisplayed()
                .enterLoginEmail(testData.getStringJsonData("login-credentials.email"))
                .enterLoginPassword(testData.getStringJsonData("login-credentials.password"))
                .clickLoginButton()
                .assertSuccessfulLogin();
        new HomePage(driver)
                .assertSuccessfulLogin(testData.getStringJsonData("login-credentials.username"))
                .clickDeleteAccountButton()
                .assertSuccessfulAccountDeletion();
    }

    @Test
    public void TC04_LoginWithIncorrectEmailAndPassword() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickSignupLoginButton();
        new LoginPage(driver)
                .assertLoginPageIsDisplayed()
                .enterLoginEmail(testData.getStringJsonData("login-credentials.email") + "invalid")
                .enterLoginPassword(testData.getStringJsonData("login-credentials.incorrectPassword") + "invalid")
                .clickLoginButton()
                .assertUnsuccessfulLogin();
    }

    @Test
    public void TC5_AddProductToCart() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickProductsButton();
        new ProductsPage(driver)
                .assertProductsPageIsDisplayed()
                .addProductToCart(1)
                .clickContinueShoppingButton()
                .addProductToCart(1)
                .clickContinueShoppingButton();
        new CartPage(driver)
                .navigateToCartPage()
                .assertCartPageIsDisplayed()
                .assertAddedProductsAreDisplayedInCart();
    }

    @Test
    public void TC06_RegistrationWithExistingEmail() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickSignupLoginButton();
        new LoginPage(driver)
                .assertLoginPageIsDisplayed()
                .enterSignUpUsername(testData.getStringJsonData("login-credentials.username"))
                .enterSignUpEmail(testData.getStringJsonData("login-credentials.email"))
                .clickSignUpButton()
                .assertEmailAlreadyExists();
    }

    @Test
    public void TC07_NavigateToTestCasesPage() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickTestCasesButton();
        new TestCasesPage(driver)
                .assertTestCasesPageIsDisplayed();
    }

    @Test
    public void TC08_NavigateToProductsPage() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickProductsButton();
        new ProductsPage(driver)
                .assertProductsPageIsDisplayed()
                .gatherProductDetails(1);
    }

    @Test
    public void TC09_SearchProduct() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .clickProductsButton();
        new ProductsPage(driver)
                .assertProductsPageIsDisplayed()
                .searchForProduct("Blue")
                .assertSearchedProductsAreDisplayed();
    }

    @Test
    public void TC10_VerifySubscription() {
        new HomePage(driver)
                .navigateToHomePage()
                .assertHomePageIsDisplayed()
                .assertSubscriptionTextIsDisplayed()
                .enterSubscriptionEmail(testData.getStringJsonData("login-credentials.email"))
                .assertSubscriptionSuccess();
    }



    @BeforeClass
    public void setUp() {
        testData = new JsonUtils("test-data.json");
        driver = new DriverManager();
    }

    @AfterClass
    public void tearDown() {
        driver.quitDriver();
    }
}
