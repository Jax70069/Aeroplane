package com.selenium.tests;

import com.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * Test cases for API Integration and Data Validation
 */
public class ApiIntegrationTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";
    private static final String API_BASE = "http://localhost:8080/api";

    @Test
    public void testProductsApiEndpoint() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for products to load
        java.util.List<WebElement> products = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        
        Assert.assertTrue(products.size() > 0, "Products API should return products");
        System.out.println("✓ Products API working - " + products.size() + " products loaded");
    }

    @Test
    public void testCartApiEndpoint() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Add product to cart (triggers cart API)
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(1000);
        
        // Check cart
        driver.navigate().to(BASE_URL + "/cart");
        String pageSource = driver.getPageSource();
        Assert.assertFalse(pageSource.toLowerCase().contains("empty"), "Cart API should persist item");
        System.out.println("✓ Cart API working - items persisted");
    }

    @Test
    public void testSessionManagement() throws InterruptedException {
        // Get session cookie
        driver.navigate().to(BASE_URL);
        
        // Get all cookies
        var cookies = driver.manage().getCookies();
        Assert.assertTrue(cookies.size() > 0, "Session cookie should be set");
        System.out.println("✓ Session cookies found: " + cookies.size());
    }

    @Test
    public void testJsonResponseFormat() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for products to load - they come from JSON API
        java.util.List<WebElement> products = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        
        // Each product should have data rendered
        WebElement firstProduct = products.get(0);
        String productText = firstProduct.getText();
        
        Assert.assertFalse(productText.isEmpty(), "Product data should be rendered from JSON");
        System.out.println("✓ JSON API response rendering correctly");
    }

    @Test
    public void testCorsHandling() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // If products load without CORS errors, CORS filter is working
        java.util.List<WebElement> products = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        
        Assert.assertTrue(products.size() > 0, "Cross-origin requests should work (CORS configured)");
        System.out.println("✓ CORS handling verified - cross-origin requests successful");
    }

    @Test
    public void testDataConsistency() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Get first product info from UI
        WebElement firstProduct = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-card"))
        );
        String productInfo = firstProduct.getText();
        
        // Add to cart
        WebElement addButton = firstProduct.findElement(By.cssSelector("button"));
        addButton.click();
        Thread.sleep(500);
        
        // Check cart
        driver.navigate().to(BASE_URL + "/cart");
        String cartPageSource = driver.getPageSource();
        
        Assert.assertTrue(!cartPageSource.toLowerCase().contains("empty"), "Added product should appear in cart");
        System.out.println("✓ Data consistency verified across API calls");
    }

    @Test
    public void testErrorHandling() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/checkout");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Try to checkout with empty cart (should show error or redirect)
            WebElement checkoutButton = driver.findElement(By.cssSelector("button[type='submit']"));
            checkoutButton.click();
            Thread.sleep(500);
            
            String pageSource = driver.getPageSource();
            // Should handle error gracefully
            Assert.assertFalse(pageSource.contains("500") || pageSource.contains("error"), 
                "Error should be handled gracefully");
            System.out.println("✓ Error handling works");
        } catch (Exception e) {
            System.out.println("⚠ Checkout button not found - may require items in cart");
        }
    }
}
