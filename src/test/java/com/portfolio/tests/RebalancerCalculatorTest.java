package com.portfolio.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RebalancerCalculatorTest extends BaseClass {

    // IBM - target=20, current=10, price=150
    // variance = -10 => BUY => shares = round(10/100 * 100000 / 150) = -67
    @Test
    public void testIbmSharesToBuy() {
        Assert.assertEquals(page.calculateShares("ibm"), -67);
    }

    // MSFT - target=20, current=20, price=90
    // variance = 0 => HOLD => shares = 0
    @Test
    public void testMsftSharesToHold() {
        Assert.assertEquals(page.calculateShares("msft"), 0);
    }

    // ORCL - target=20, current=30, price=220
    // variance = +10 => SELL => shares = round(10/100 * 100000 / 220) = 45
    @Test
    public void testOrclSharesToSell() {
        Assert.assertEquals(page.calculateShares("orcl"), 45);
    }

    // AAPL - target=20, current=20, price=450
    // variance = 0 => HOLD => shares = 0
    @Test
    public void testAaplSharesToHold() {
        Assert.assertEquals(page.calculateShares("aapl"), 0);
    }

    // HD - target=20, current=20, price=70
    // variance = 0 => HOLD => shares = 0
    @Test
    public void testHdSharesToHold() {
        Assert.assertEquals(page.calculateShares("hd"), 0);
    }
}
