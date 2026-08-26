package com.portfolio.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// This class is used to set up and close the browser
public class DriverManager {

    // store the driver so we can use it in tests
    private static WebDriver driver;

    // this method opens Chrome browser
    public static void initDriver() {
        // this automatically downloads the correct chromedriver
        WebDriverManager.chromedriver().setup();

        // set options for the browser
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // run without opening browser window
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1280,800");

        // create the driver
        driver = new ChromeDriver(options);
    }

    // this method returns the driver so tests can use it
    public static WebDriver getDriver() {
        return driver;
    }

    // this method closes the browser after tests are done
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
