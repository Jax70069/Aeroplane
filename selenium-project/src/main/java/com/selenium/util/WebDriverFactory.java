package com.selenium.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * WebDriver Factory for creating and managing WebDriver instances
 */
public class WebDriverFactory {

    public enum BrowserType {
        CHROME, FIREFOX
    }

    /**
     * Create a WebDriver instance based on browser type
     */
    public static WebDriver createDriver(BrowserType browserType) {
        switch (browserType) {
            case CHROME:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                // Uncomment for headless mode
                // chromeOptions.addArguments("--headless");
                return new ChromeDriver(chromeOptions);
            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                // Uncomment for headless mode
                // firefoxOptions.addArguments("--headless");
                return new FirefoxDriver(firefoxOptions);
            default:
                throw new IllegalArgumentException("Unsupported browser type: " + browserType);
        }
    }

    /**
     * Create a Chrome WebDriver (default)
     */
    public static WebDriver createChromeDriver() {
        return createDriver(BrowserType.CHROME);
    }

    /**
     * Create a Firefox WebDriver
     */
    public static WebDriver createFirefoxDriver() {
        return createDriver(BrowserType.FIREFOX);
    }
}
