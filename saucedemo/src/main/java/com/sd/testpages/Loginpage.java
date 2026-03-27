package com.sd.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {

	WebDriver driver;

	public Loginpage(WebDriver driver) {
		this.driver = driver;
	}

	By usernameLocator = By.id("user-name");
	By passwordLocator = By.id("password");
	By loginBtnLocator = By.id("login-button");
	By errorMsgLocator = By.xpath("//h3[@data-test='error']");

	public void login(String username, String password) {
		WebElement usernameField = driver.findElement(usernameLocator);
		usernameField.clear();
		usernameField.sendKeys(username);
		
		WebElement passwordField = driver.findElement(passwordLocator);
		passwordField.clear();
		passwordField.sendKeys(password);
		WebElement loginBtn = driver.findElement(loginBtnLocator);
		loginBtn.click();
	}

	public boolean isErrorDisplayed() {
		return driver.findElements(errorMsgLocator).size() > 0;
	}

	public boolean isLoginSuccessful() {
		return driver.getCurrentUrl().contains("inventory");
	}
}