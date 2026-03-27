package com.sd.testrunner;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.sd.testbase.Baseclass;
import com.sd.testpages.Cartpage;
import com.sd.testpages.Checkoutpage;
import com.sd.testpages.CompletePage;
import com.sd.testpages.Loginpage;
import com.sd.testpages.OverviewPage;
import com.sd.testpages.Productpage;
import com.sd.testutils.Excelutils;
import com.sd.testutils.Screenshots;

import org.apache.logging.log4j.Logger;
import com.sd.testutils.Loggerutils;

public class SauceDemoTest extends Baseclass {

	Loginpage login;
    Productpage products;
    Cartpage cart;
    Checkoutpage checkout;
    OverviewPage overview;
    CompletePage complete;
    Excelutils excel;
    Logger logger;
    String time;

    @BeforeClass
    public void initializePages() throws Exception {

        login = new Loginpage(driver);
        products = new Productpage(driver);
        cart = new Cartpage(driver);
        checkout = new Checkoutpage(driver);
        overview = new OverviewPage(driver);
        complete = new CompletePage(driver);
        logger = Loggerutils.getLogger(SauceDemoTest.class);
        excel = new Excelutils();
        time = new java.text.SimpleDateFormat("dd-MM-yyyy_HH-mm-ss")
                .format(new java.util.Date());
    }

    @Test(priority = 1)
    public void invalidLoginTest() {
        logger.info("Starting Invalid Login Test");
        login.login("wrong_user", "secret_sauce");
        Assert.assertTrue(login.isErrorDisplayed(),
                "Error message NOT displayed for invalid login");
        logger.info("Invalid Login Test Completed");
    }

    @Test(priority = 2)
    public void validLoginTest() {
        logger.info("Starting Valid Login Test");
        login.login("standard_user", "secret_sauce");
        Assert.assertTrue(login.isLoginSuccessful(),
                "Login failed with valid credentials");
        logger.info("Valid Login Successful");
    }

    @Test(dependsOnMethods = "validLoginTest")
    public void fetchProductDetailsTest() {
        logger.info("Fetching product details");
        List<String[]> data = products.getProductDetails();
        Assert.assertTrue(data.size() > 0,
                "Product list is empty");
        excel.writeData("src/test/resources/products_" + time + ".xlsx", data);
        logger.info("Product details saved to Excel");
    }

    @Test(dependsOnMethods = "validLoginTest")
    public void addProductToCartTest() {
        logger.info("Adding product to cart");
        products.addFirstProductToCart();
        Assert.assertTrue(products.isProductAddedToCart(),
                "Product not added to cart");
        logger.info("Product added to cart successfully");
    }

    @Test(dependsOnMethods = "addProductToCartTest")
    public void navigateToCartTest() {
        logger.info("Navigating to cart page");
        cart.goToCart();
        Assert.assertTrue(cart.isCartPageDisplayed(),
                "Cart page not displayed");
    }

    @Test(dependsOnMethods = "navigateToCartTest")
    public void checkoutTest() {
        logger.info("Clicking checkout button");
        cart.checkout();
        Assert.assertTrue(cart.isCheckoutPageDisplayed(),
                "Checkout page not opened");
    }

    @Test(dependsOnMethods = "checkoutTest")
    public void enterCheckoutDetailsTest() {
        logger.info("Entering checkout details");
        checkout.enterDetails("admin", "admin", "600001");
        Assert.assertTrue(checkout.isOverviewPageDisplayed(),
                "Overview page not displayed");
    }

    @Test(dependsOnMethods = "enterCheckoutDetailsTest")
    public void overviewTest() {
        logger.info("Validating overview page and capturing screenshot");
        Assert.assertTrue(overview.isOverviewPageLoaded(),
                "Overview page not loaded");
        String path = System.getProperty("user.dir")
                + "/screenshots/checkoutOverview_" + time + ".png";
        Screenshots.capture(driver, path);
        logger.info("Screenshot captured at: " + path);
        overview.finishOrder();
    }

    @Test(dependsOnMethods = "overviewTest")
    public void completeOrderTest() {
        Assert.assertTrue(complete.isOrderCompleted(),
                "Order not completed successfully");
        complete.logout();
        logger.info("Completing order and logging out");
    }
}
