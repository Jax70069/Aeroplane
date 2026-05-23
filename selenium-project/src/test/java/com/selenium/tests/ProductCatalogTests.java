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
 * Test cases for the Product Catalog and Shop page
 */
public class ProductCatalogTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testCatalogPageLoads() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card")));
        
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("shop") || pageSource.contains("product"), 
            "Shop page should display products");
        System.out.println("✓ Catalog page loaded successfully");
    }

    @Test
    public void testProductsDisplayed() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for at least one product to be displayed
        java.util.List<WebElement> products = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-card"))
        );
        
        Assert.assertTrue(products.size() > 0, "At least one product should be displayed");
        System.out.println("✓ Found " + products.size() + " products");
    }

    @Test
    public void testProductDetailsVisible() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement firstProduct = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-card"))
        );
        
        // Check that product details are present
        String productText = firstProduct.getText();
        Assert.assertFalse(productText.isEmpty(), "Product should have details");
        System.out.println("✓ Product details visible: " + productText);
    }

    @Test
    public void testAddToCartButton() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector(".product-card button"))
        );
        
        Assert.assertNotNull(addButton, "Add to cart button should exist");
        Assert.assertTrue(addButton.isDisplayed(), "Add to cart button should be visible");
        System.out.println("✓ Add to cart button is visible and clickable");
    }

    @Test
    public void testNavigateToShopFromHome() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Click Shop link
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-card")));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("catalog"), "Should navigate to catalog page");
        System.out.println("✓ Navigation to shop successful");
    }
}
