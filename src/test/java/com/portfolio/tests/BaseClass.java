package com.portfolio.tests;

import com.portfolio.pages.RebalancerPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;

public class BaseClass {

    protected WebDriver driver;

    protected RebalancerPage page;

    protected static final String APP_URL = "file:///" + new File("app/index.html").getAbsolutePath().replace("\\", "/");

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        page = new RebalancerPage(driver);
        page.open(APP_URL);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
