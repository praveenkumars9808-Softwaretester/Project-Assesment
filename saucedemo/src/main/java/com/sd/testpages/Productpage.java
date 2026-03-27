package com.sd.testpages;



import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Productpage {

    WebDriver driver;

    public Productpage(WebDriver driver) {
        this.driver = driver;
    }

    By productNamesLocator = By.className("inventory_item_name");
    By productPricesLocator = By.className("inventory_item_price");
    By productDescLocator = By.className("inventory_item_desc");
    By addToCartBtnLocator = By.xpath("(//button[contains(text(),'Add to cart')])[1]");

    public List<String[]> getProductDetails() {
        List<WebElement> names = driver.findElements(productNamesLocator);
        List<WebElement> prices = driver.findElements(productPricesLocator);
        List<WebElement> desc = driver.findElements(productDescLocator);

        List<String[]> data = new ArrayList<>();

        for (int i = 0; i < names.size(); i++) {
            data.add(new String[]{
                    names.get(i).getText(),
                    prices.get(i).getText(),
                    desc.get(i).getText()
            });
        }
        return data;
    }

    public void addFirstProductToCart() {
        driver.findElement(addToCartBtnLocator).click();
    }
    public boolean isProductAddedToCart() {
        return driver.findElement(By.className("shopping_cart_badge")).isDisplayed();
    }
}