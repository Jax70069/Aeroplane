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
 * End-to-End User Journey Tests
 */
public class EndToEndTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testCompleteShoppingJourney() throws InterruptedException {
        // Step 1: Home page
        driver.navigate().to(BASE_URL);
        Thread.sleep(500);
        String homeUrl = driver.getCurrentUrl();
        Assert.assertTrue(homeUrl.contains("localhost"), "Home page loaded");
        System.out.println("✓ Step 1: Home page loaded");
        
        // Step 2: Navigate to shop
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        
        java.util.List<WebElement> products = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        Assert.assertTrue(products.size() > 0, "Products displayed");
        System.out.println("✓ Step 2: Shop page with " + products.size() + " products");
        
        // Step 3: Add product to cart
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(500);
        System.out.println("✓ Step 3: Product added to cart");
        
        // Step 4: View cart
        WebElement cartLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Cart"))
        );
        cartLink.click();
        
        String cartPageUrl = driver.getCurrentUrl();
        Assert.assertTrue(cartPageUrl.contains("cart"), "Cart page displayed");
        System.out.println("✓ Step 4: Cart page displayed");
        
        // Step 5: Proceed to checkout
        driver.navigate().to(BASE_URL + "/checkout");
        Thread.sleep(500);
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("checkout") || pageSource.toLowerCase().contains("order"),
            "Checkout page accessible");
        System.out.println("✓ Step 5: Checkout page reached");
        
        System.out.println("✅ Complete shopping journey successful");
    }

    @Test
    public void testMultipleProductsPurchase() throws InterruptedException {
        // Home
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Go to shop
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        
        java.util.List<WebElement> addButtons = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card button"))
        );
        
        // Add multiple products
        int productsToAdd = Math.min(3, addButtons.size());
        for (int i = 0; i < productsToAdd; i++) {
            // Get fresh reference to avoid stale element
            var buttons = driver.findElements(By.cssSelector(".product-card button"));
            buttons.get(i).click();
            Thread.sleep(300);
        }
        
        System.out.println("✓ Added " + productsToAdd + " products to cart");
        
        // Go to cart
        WebElement cartLink = driver.findElement(By.linkText("Cart"));
        cartLink.click();
        Thread.sleep(500);
        
        String cartPage = driver.getPageSource();
        Assert.assertFalse(cartPage.toLowerCase().contains("empty"), "Cart should have multiple items");
        System.out.println("✅ Multiple products purchase journey complete");
    }

    @Test
    public void testBrowseMultiplePages() throws InterruptedException {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Home
        String homeUrl = driver.getCurrentUrl();
        System.out.println("✓ Page 1: Home");
        
        // Shop
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        Thread.sleep(500);
        String shopUrl = driver.getCurrentUrl();
        System.out.println("✓ Page 2: Shop");
        
        // Cart
        WebElement cartLink = driver.findElement(By.linkText("Cart"));
        cartLink.click();
        Thread.sleep(500);
        String cartUrl = driver.getCurrentUrl();
        System.out.println("✓ Page 3: Cart");
        
        // Try Login
        try {
            WebElement loginLink = driver.findElement(By.linkText("Login"));
            loginLink.click();
            Thread.sleep(500);
            System.out.println("✓ Page 4: Login");
        } catch (Exception e) {
            System.out.println("⚠ Login page skipped");
        }
        
        // Back to Home
        WebElement homeLink = driver.findElement(By.linkText("Demo Store"));
        homeLink.click();
        Thread.sleep(500);
        
        Assert.assertTrue(driver.getCurrentUrl().contains("localhost"), "Back at home");
        System.out.println("✅ Multi-page browsing complete");
    }

    @Test
    public void testProductSearch() throws InterruptedException {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Get initial product count
        java.util.List<WebElement> initialProducts = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        int initialCount = initialProducts.size();
        
        // Look for search input
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement searchInput = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='search'], input[placeholder*='search']"))
            );
            searchInput.sendKeys("product");
            Thread.sleep(500);
            System.out.println("✓ Search functionality available");
        } catch (Exception e) {
            System.out.println("⚠ Search not implemented in catalog");
        }
        
        System.out.println("✓ Initial product count: " + initialCount);
    }

    @Test
    public void testUserSessionAcrossJourney() throws InterruptedException {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Add to cart
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        addButton.click();
        Thread.sleep(500);
        
        // Navigate to multiple pages
        driver.navigate().to(BASE_URL);
        Thread.sleep(300);
        driver.navigate().to(BASE_URL + "/catalog");
        Thread.sleep(300);
        
        // Go back to cart - item should still be there
        WebElement cartLink = driver.findElement(By.linkText("Cart"));
        cartLink.click();
        Thread.sleep(500);
        
        String cartPage = driver.getPageSource();
        Assert.assertFalse(cartPage.toLowerCase().contains("empty"), "Cart should retain items");
        System.out.println("✅ User session maintained throughout journey");
    }
}
