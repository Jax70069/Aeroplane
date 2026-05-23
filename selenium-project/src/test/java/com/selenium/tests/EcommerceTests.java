package com.selenium.tests;

import com.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Sample test class for the E-commerce application
 */
public class EcommerceTests extends BaseTest {

    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testPageTitle() {
        driver.navigate().to(BASE_URL);
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertNotNull(title, "Page title should not be null");
    }

    @Test
    public void testPageLoads() {
        driver.navigate().to(BASE_URL);
        String pageSource = driver.getPageSource();
        Assert.assertNotNull(pageSource, "Page source should not be null");
        System.out.println("✓ Page loaded successfully");
    }

    @Test
    public void testNavigateToApplication() {
        driver.navigate().to(BASE_URL);
        
        // Wait for page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("localhost"), "Should navigate to localhost");
        System.out.println("✓ Successfully navigated to: " + currentUrl);
    }
}
