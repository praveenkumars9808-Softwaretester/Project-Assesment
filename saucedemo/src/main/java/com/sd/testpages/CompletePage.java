package com.sd.testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CompletePage {
	WebDriver driver;

	public CompletePage(WebDriver driver) {
		this.driver = driver;
	}

	By openMenuLocator = By.id("react-burger-menu-btn");
	By logoutBtnLocator = By.id("logout_sidebar_link");

	 public void logout() {
	        driver.findElement(openMenuLocator).click();
	        driver.findElement(logoutBtnLocator).click();
	    }
	 public boolean isOrderCompleted() {
		    return driver.findElement(By.className("complete-header"))
		                 .getText().contains("Thank you");
		}
}
