package com.sd.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Checkoutpage {

	WebDriver driver;

	public Checkoutpage(WebDriver driver) {
		this.driver = driver;
	}

	By firstNameLocator = By.id("first-name");
	By lastNameLocator = By.id("last-name");
	By postalCodeLocator = By.id("postal-code");
	By continueBtnLocator = By.id("continue");

	public void enterDetails(String firstname,String lastname, String postalCode) {
		WebElement firstnameField = driver.findElement(firstNameLocator);
		firstnameField.clear();
		firstnameField.sendKeys(firstname);
		
		WebElement lastnameField = driver.findElement(lastNameLocator);
		lastnameField.clear();
		lastnameField.sendKeys(lastname);
		
		WebElement postalField = driver.findElement(postalCodeLocator);
		postalField.clear();
		postalField.sendKeys(postalCode);
		
		WebElement continueBtn = driver.findElement(continueBtnLocator);
		continueBtn.click();
	}

	public boolean isOverviewPageDisplayed() {
	    return driver.getCurrentUrl().contains("checkout-step-two");
	}
}