package com.fenix.order_fulfillment_platform.util;

import java.util.Set;

public class CurrencyValidator {
    
    private static final Set<String> SUPPORTED_CURRENCIES = Set.of(
        "USD", "EUR", "GBP", "JPY", "AUD", "CAD", "CHF", "CNY",
        "INR"  // Indian Rupee
    );
    
    public static boolean isSupported(String currency) {
        return currency != null && SUPPORTED_CURRENCIES.contains(currency.toUpperCase());
    }
    
    public static Set<String> getSupportedCurrencies() {
        return SUPPORTED_CURRENCIES;
    }
}
