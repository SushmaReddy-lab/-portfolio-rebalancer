package com.portfolio.tests;

import com.portfolio.utils.SymbolValidator;
import org.testng.annotations.Test;

public class SymbolValidatorTest {

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNullSymbolThrowsException() {
        SymbolValidator.validate(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testEmptySymbolThrowsException() {
        SymbolValidator.validate("");
    }
}
