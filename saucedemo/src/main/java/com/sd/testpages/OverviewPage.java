package com.sd.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage {

    WebDriver driver;

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    By finishBtnLocator = By.id("finish");

    public void finishOrder() {
        driver.findElement(finishBtnLocator).click();
    }
    public boolean isOverviewPageLoaded() {
        return driver.getCurrentUrl().contains("checkout-step-two");
    }
}
