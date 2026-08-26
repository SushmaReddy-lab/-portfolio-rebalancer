package com.portfolio.utils;

public class SymbolValidator {

    public static void validate(String symbol) {
        if (symbol == null || symbol.isEmpty()) {
            throw new IllegalArgumentException("Symbol cannot be null or empty");
        }
    }
}
