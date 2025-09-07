package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.LogUtils;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ProductsPage {
    private final DriverManager driverManager;
    private String productName, category, price, availability, condition, brand, searchedProductName;
    public static Map<Integer, Map<String, Integer>> cart;
    private Map<String, Integer> cartData;
    private final By allProductsText = By.cssSelector(".title.text-center");
    private final By searchedProducts = allProductsText;
    private final By searchProductInput = By.id("search_product");
    private final By searchButton = By.xpath("//button[@id='submit_search']");
    private final By continueShoppingButton = By.cssSelector(".btn.btn-success.close-modal.btn-block");

    public ProductsPage(DriverManager driverManager) {
        this.driverManager = driverManager;
        cart = new HashMap<>();
        cartData = new HashMap<>();
    }

    // Example method to navigate to the Contact Us page
    @Step("Navigate to Contact Us Page")
    public ProductsPage navigateToProductsPage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("productPageURL"));
        return this;
    }

    @Step("Gather Product Details")
    public ProductsPage gatherProductDetails(int productNumber) {
        By viewProductButton = By.cssSelector("a[href='/product_details/" + productNumber + "']");
        By addToCartButton = driverManager.element().locateElementAbove(viewProductButton, By.tagName("a"));
        By productNameLocator = driverManager.element().locateElementAbove(addToCartButton, By.tagName("p"));
        By priceLocator = driverManager.element().locateElementAbove(productNameLocator, By.tagName("h2"));
        productName = driverManager.element().getText(productNameLocator);
        price = driverManager.element().getText(priceLocator);
        clickViewProductsButton(productNumber);
        productNameLocator = By.xpath("//h2[normalize-space()='" + productName + "']");
        priceLocator = By.xpath("//span[normalize-space()='" + price + "']");
        By categoryLocator = driverManager.element().locateElementBelow(productNameLocator, By.tagName("p"));
        By availabilityLocator = By.xpath("//div[@class='product-details']//p[2]");
        By conditionLocator = By.xpath("//body//section//p[3]");
        By brandLocator = By.xpath("//body//section//p[4]");
        category = driverManager.element().getText(categoryLocator);
        availability = driverManager.element().getText(availabilityLocator).substring("Availability: ".length() + 2);
        condition = driverManager.element().getText(conditionLocator).substring("Condition: ".length() + 2);
        brand = driverManager.element().getText(brandLocator).substring("Brand: ".length() + 2);
        LogUtils.info("Product Name: " + productName + ", Price: " + price + ", Category: " + category +
                      ", Availability: " + availability + ", Condition: " + condition + ", Brand: " + brand);
        return this;
    }

    @Step("Add Product to Cart")
    public ProductsPage addProductToCart(int productNumber) {
        By viewProductButton = By.cssSelector("a[href='/product_details/" + productNumber + "']");
        By addToCartButton = driverManager.element().locateElementAbove(viewProductButton, By.tagName("a"));
        By productNameLocator = driverManager.element().locateElementAbove(addToCartButton, By.tagName("p"));
        By priceLocator = driverManager.element().locateElementAbove(productNameLocator, By.tagName("h2"));
        cartData.merge("Product" + productNumber, 1, Integer::sum);
        cartData.put("Price" + productNumber, Integer.parseInt(driverManager.element().getText(priceLocator).substring("Rs. ".length())));
        cartData.put("TotalPrice" + productNumber, cartData.get("Price" + productNumber) * cartData.get("Product" + productNumber));
        cart.put(productNumber, cartData);
        driverManager.element().clickElement(addToCartButton);
        LogUtils.info("Product added to cart: " + productName);
        return this;
    }

    @Step("Click on View Products Button")
    public ProductsPage clickViewProductsButton(int productNumber) {
        By viewProductButton = By.cssSelector("a[href='/product_details/" + productNumber + "']");
        driverManager.element().clickElement(viewProductButton);
        return this;
    }

    @Step("Click on Continue Shopping Button")
    public ProductsPage clickContinueShoppingButton() {
        driverManager.element().clickElement(continueShoppingButton);
        LogUtils.info("Continuing shopping after adding product to cart.");
        return this;
    }

    @Step("Search for Product: {productName}")
    public ProductsPage searchForProduct(String productName) {
        searchedProductName = productName;
        driverManager.element().sendData(searchProductInput, productName);
        LogUtils.info("Searching for product: " + productName);
        driverManager.element().clickElement(searchButton);
        return this;
    }

    @Step("Assert Test Cases Page is displayed")
    public ProductsPage assertProductsPageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(allProductsText), "ALL PRODUCTS", "All Products text is not displayed");
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("productPageURL"), "Test Cases Page is not displayed");
        return this;
    }

    @Step("Assert Searched Products are displayed")
    public ProductsPage assertSearchedProductsAreDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.element().getText(searchedProducts), "SEARCHED PRODUCTS", "Searched products are not displayed");
        By viewProductButton = By.cssSelector("a[href='/product_details/1']");
        By addToCartButton = driverManager.element().locateElementAbove(viewProductButton, By.tagName("a"));
        By productNameLocator = driverManager.element().locateElementAbove(addToCartButton, By.tagName("p"));
        driverManager.hardAssert().assertTrue(driverManager.element().getText(productNameLocator).contains(searchedProductName), "Searched product name does not match: " + searchedProductName);
        return this;
    }
}
