package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.portfolio.utils.SymbolValidator;

public class RebalancerPage {

    private WebDriver driver;

    public RebalancerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    // Returns signed shares: negative = BUY, positive = SELL, 0 = HOLD
    public int calculateShares(String symbol) {
        SymbolValidator.validate(symbol);
        int totalAssets = Integer.parseInt(driver.findElement(By.id("total-assets")).getAttribute("value"));
        int target  = Integer.parseInt(driver.findElement(By.id(symbol + "-target")).getAttribute("value"));
        int current = Integer.parseInt(driver.findElement(By.id(symbol + "-current")).getAttribute("value"));
        int price   = Integer.parseInt(driver.findElement(By.id(symbol + "-price")).getAttribute("value"));

        int variance = current - target;
        int shares = (int) Math.round(Math.abs(variance) * totalAssets / 100.0 / price);

        if (variance < 0) return -shares;  // BUY
        if (variance > 0) return +shares;  // SELL
        return 0;                           // HOLD
    }
}
