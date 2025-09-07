package com.automationexcercise.pages;

import com.automationexcercise.drivers.DriverManager;
import com.automationexcercise.utils.PropertiesUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private final DriverManager driverManager;

    public CartPage(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Step("Navigate to Cart Page")
    public CartPage navigateToCartPage() {
        driverManager.browser().navigateToUrl(PropertiesUtils.getProperty("cartPageURL"));
        return this;
    }

    @Step("Assert added products are displayed in the cart")
    public CartPage assertAddedProductsAreDisplayedInCart() {
        for (int i = 0; i < ProductsPage.cart.size(); i++) {
            By quantityField = By.cssSelector("tr[id='product-" + (i + 1) + "'] button[class='disabled']");
            By priceArea = By.cssSelector("tr[id='product-" + (i + 1) + "'] td[class='cart_price'] p") ;
            By totalPriceArea = By.cssSelector("tr[id='product-" + (i + 1) + "'] p[class='cart_total_price']");
            driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(quantityField), "Quantity field is not displayed in the cart");
            driverManager.hardAssert().assertTrue(driverManager.element().getText(quantityField).contains(ProductsPage.cart.get(i+1).get("Product" + (i + 1)).toString()), "Quantity in the cart does not match the expected value");
            driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(priceArea), "Price area is not displayed in the cart");
            driverManager.hardAssert().assertTrue(driverManager.element().getText(priceArea).contains(ProductsPage.cart.get(i+1).get("Price" + (i + 1)).toString()), "Price in the cart does not match the expected value");
            driverManager.hardAssert().assertTrue(driverManager.element().isElementDisplayed(totalPriceArea), "Total price area is not displayed in the cart");
            driverManager.hardAssert().assertTrue(driverManager.element().getText(totalPriceArea).contains(ProductsPage.cart.get(i+1).get("TotalPrice" + (i + 1)).toString()), "Total price in the cart does not match the expected value");
        }
        return this;
    }

    @Step("Assert Cart Page is displayed")
    public CartPage assertCartPageIsDisplayed() {
        driverManager.hardAssert().assertEquals(driverManager.browser().getCurrentUrl(), PropertiesUtils.getProperty("cartPageURL"), "Cart Page is not displayed");
        return this;
    }
}
