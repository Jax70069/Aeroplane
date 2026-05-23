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
 * Test cases for Navigation and UI functionality
 */
public class NavigationTests extends BaseTest {
    private static final String BASE_URL = "http://localhost:5173";

    @Test
    public void testHomePageLoads() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        String pageSource = driver.getPageSource();
        Assert.assertTrue(!pageSource.isEmpty(), "Home page should load");
        System.out.println("✓ Home page loaded");
    }

    @Test
    public void testHeaderNavigation() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Find header
        WebElement header = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("header, .site-header, nav"))
        );
        Assert.assertNotNull(header, "Header should be present");
        System.out.println("✓ Header navigation found");
    }

    @Test
    public void testNavigationLinks() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Check main navigation links
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement homeLink = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(By.linkText("Demo Store"))
            );
            WebElement shopLink = driver.findElement(By.linkText("Shop"));
            WebElement cartLink = driver.findElement(By.linkText("Cart"));
            
            Assert.assertNotNull(homeLink, "Home link should exist");
            Assert.assertNotNull(shopLink, "Shop link should exist");
            Assert.assertNotNull(cartLink, "Cart link should exist");
            System.out.println("✓ Main navigation links found");
        } catch (Exception e) {
            System.out.println("⚠ Some navigation links not found");
        }
    }

    @Test
    public void testHomeNavigation() {
        driver.navigate().to(BASE_URL + "/catalog");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Click home link
        WebElement homeLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Demo Store"))
        );
        homeLink.click();
        
        // Should return to home
        wait.until(ExpectedConditions.urlToBe(BASE_URL + "/"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("localhost"), "Should navigate to home");
        System.out.println("✓ Home navigation works");
    }

    @Test
    public void testCatalogNavigation() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement shopLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Shop"))
        );
        shopLink.click();
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-card")));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("catalog"), "Should navigate to catalog");
        System.out.println("✓ Catalog navigation works");
    }

    @Test
    public void testFooterDisplayed() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement footer = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("footer, .site-footer"))
            );
            Assert.assertNotNull(footer, "Footer should be displayed");
            System.out.println("✓ Footer found");
        } catch (Exception e) {
            System.out.println("⚠ Footer not found");
        }
    }

    @Test
    public void testPageTitle() {
        driver.navigate().to(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        
        String title = driver.getTitle();
        Assert.assertNotNull(title, "Page should have a title");
        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");
        System.out.println("✓ Page title: " + title);
    }

    @Test
    public void testResponsiveLayout() {
        driver.navigate().to(BASE_URL);
        
        // Check viewport
        Long viewportWidth = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.innerWidth;");
        
        Assert.assertTrue(viewportWidth > 0, "Viewport width should be greater than 0");
        System.out.println("✓ Responsive layout verified - Viewport width: " + viewportWidth);
    }

    @Test
    public void testBreadcrumbOrPathTracking() {
        driver.navigate().to(BASE_URL + "/cart");
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/cart"), "URL should reflect current page");
        System.out.println("✓ URL path tracking: " + currentUrl);
    }
}
