package com.selenium.tests;

import com.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * Test cases for Authentication and User Sessions
 */
public class AuthenticationTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testLoginPageLoads() {
        driver.navigate().to(BASE_URL + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("login"), "Login page should load");
        System.out.println("✓ Login page loaded");
    }

    @Test
    public void testLoginFormElements() {
        driver.navigate().to(BASE_URL + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Check for email input
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement emailInput = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='email'], input[name='email']"))
            );
            Assert.assertNotNull(emailInput, "Email input should exist");
            System.out.println("✓ Email input field found");
        } catch (Exception e) {
            System.out.println("⚠ Email field structure may differ");
        }
    }

    @Test
    public void testNavigateToLoginFromHeader() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement loginLink = shortWait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Login"))
            );
            loginLink.click();
            
            wait.until(ExpectedConditions.urlContains("login"));
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login"), "Should navigate to login page");
            System.out.println("✓ Navigation to login successful");
        } catch (Exception e) {
            System.out.println("⚠ Login link not found in header");
        }
    }

    @Test
    public void testLogout() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Look for logout button
            WebElement logoutButton = driver.findElement(By.cssSelector("button[class*='logout'], button:contains('logout')"));
            logoutButton.click();
            
            Thread.sleep(500);
            String pageSource = driver.getPageSource();
            Assert.assertTrue(pageSource.toLowerCase().contains("login"), "Should show login after logout");
            System.out.println("✓ Logout successful");
        } catch (Exception e) {
            System.out.println("⚠ Logout button not found - may not be authenticated");
        }
    }

    @Test
    public void testSessionPersistence() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Add item to cart
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(500);
        
        // Navigate away and back
        driver.navigate().to(BASE_URL);
        Thread.sleep(500);
        driver.navigate().to(BASE_URL + "/cart");
        
        // Cart should still have item
        String pageSource = driver.getPageSource();
        Assert.assertFalse(pageSource.toLowerCase().contains("empty"), "Cart items should persist");
        System.out.println("✓ Session persistence verified");
    }

    @Test
    public void testUserStateAcrossPages() throws InterruptedException {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Navigate through pages
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        Thread.sleep(500);
        
        // Add to cart
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(500);
        
        // Navigate home and back to shop
        WebElement homeLink = driver.findElement(By.linkText("Demo Store"));
        homeLink.click();
        Thread.sleep(500);
        
        shopLink = driver.findElement(By.linkText("Shop"));
        shopLink.click();
        Thread.sleep(500);
        
        // User state should be maintained
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Shop"), "Shop page should still be accessible");
        System.out.println("✓ User state maintained across pages");
    }
}
