package com.sd.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Cartpage {

    WebDriver driver;

    public Cartpage(WebDriver driver) {
        this.driver = driver;
    }

    By cartIconLocator = By.className("shopping_cart_link");
    By checkoutBtnLocator = By.id("checkout");

    public void goToCart() {
        driver.findElement(cartIconLocator).click();
    }

    public void checkout() {
        driver.findElement(checkoutBtnLocator).click();
    }
    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("cart");
    }
    public boolean isCheckoutPageDisplayed() {
        return driver.getCurrentUrl().contains("checkout-step-one");
    }

}