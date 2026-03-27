package com.sd.testbase;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.sd.testutils.Loggerutils;

public class Baseclass {
	protected WebDriver driver;
	Logger logger = Loggerutils.getLogger(Baseclass.class);

	@BeforeSuite
	public void setup() {
		logger.info("========== Test Suite Execution Started ==========");

		logger.info("Launching Chrome browser with custom options");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-save-password-bubble");

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);

		logger.info("Browser launched successfully");

		driver.manage().window().maximize();
		logger.info("Browser window maximized");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		logger.info("Implicit wait set to 30 seconds");

		driver.get("https://www.saucedemo.com/");
		logger.info("Navigated to URL: https://www.saucedemo.com/");
	}

	@AfterSuite
	public void tearDown() {
		logger.info("Closing browser and ending test execution");

		if (driver != null) {
			driver.quit();
			logger.info("Browser closed successfully");
		}

		logger.info("========== Test Suite Execution Completed ==========");
	}
}