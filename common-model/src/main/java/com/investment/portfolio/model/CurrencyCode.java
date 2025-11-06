package com.investment.portfolio.model;

/**
 * Currency codes matching COBOL COMMON copybook
 */
public enum CurrencyCode {
    USD("USD", "US Dollar"),
    EUR("EUR", "Euro"),
    GBP("GBP", "British Pound"),
    JPY("JPY", "Japanese Yen"),
    CAD("CAD", "Canadian Dollar");

    private final String code;
    private final String description;

    CurrencyCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static CurrencyCode fromCode(String code) {
        for (CurrencyCode currency : values()) {
            if (currency.code.equals(code)) {
                return currency;
            }
        }
        throw new IllegalArgumentException("Unknown currency code: " + code);
    }
}
