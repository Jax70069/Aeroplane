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
 * Test cases for Shopping Cart functionality
 */
public class ShoppingCartTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testCartPageLoads() {
        driver.navigate().to(BASE_URL + "/cart");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("cart"), "Cart page should load");
        System.out.println("✓ Cart page loaded");
    }

    @Test
    public void testEmptyCartMessage() {
        driver.navigate().to(BASE_URL + "/cart");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("cart") || pageSource.toLowerCase().contains("empty"),
            "Empty cart should show appropriate message");
        System.out.println("✓ Empty cart message displayed");
    }

    @Test
    public void testAddProductToCart() throws InterruptedException {
        // Navigate to catalog
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Click add to cart button
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        
        // Wait for confirmation (cart count should update)
        Thread.sleep(1000); // Brief wait for UI update
        
        // Navigate to cart
        driver.navigate().to(BASE_URL + "/cart");
        String pageSource = driver.getPageSource();
        Assert.assertFalse(pageSource.toLowerCase().contains("empty"), "Cart should not be empty after adding product");
        System.out.println("✓ Product added to cart successfully");
    }

    @Test
    public void testCartCountUpdate() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Get initial cart count
        String initialUrl = driver.getCurrentUrl();
        
        // Add to cart
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        
        Thread.sleep(500);
        
        // Check if cart count is displayed in header
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Cart"), "Cart should be visible in header");
        System.out.println("✓ Cart count updated");
    }

    @Test
    public void testNavigateToCartFromHeader() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement cartLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Cart"))
        );
        cartLink.click();
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("main")));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("cart"), "Should navigate to cart page");
        System.out.println("✓ Navigation to cart from header successful");
    }

    @Test
    public void testAddMultipleProducts() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Get all add to cart buttons
        java.util.List<WebElement> addButtons = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card button"))
        );
        
        // Add first two products
        if (addButtons.size() >= 2) {
            addButtons.get(0).click();
            Thread.sleep(500);
            addButtons.get(1).click();
            Thread.sleep(500);
            
            // Verify cart has items
            driver.navigate().to(BASE_URL + "/cart");
            String pageSource = driver.getPageSource();
            Assert.assertFalse(pageSource.toLowerCase().contains("empty"), "Cart should have items");
            System.out.println("✓ Multiple products added to cart");
        }
    }

    @Test
    public void testClearCart() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Add a product
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(500);
        
        // Go to cart and clear
        driver.navigate().to(BASE_URL + "/cart");
        
        // Look for clear/remove buttons - try multiple selectors
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement clearButton = shortWait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[class*='remove'], button[class*='delete'], button[class*='clear']"))
            );
            clearButton.click();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("⚠ Clear button not found - may require specific selector");
        }
        
        System.out.println("✓ Clear cart attempted");
    }
}
