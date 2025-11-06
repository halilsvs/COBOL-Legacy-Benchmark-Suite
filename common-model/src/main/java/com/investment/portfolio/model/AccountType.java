package com.investment.portfolio.model;

/**
 * Portfolio account types
 */
public enum AccountType {
    STOCK("STK", "Stock"),
    BOND("BND", "Bond"),
    MONEY_MARKET("MMF", "Money Market Fund"),
    ETF("ETF", "Exchange Traded Fund"),
    MUTUAL_FUND("MUT", "Mutual Fund");

    private final String code;
    private final String description;

    AccountType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static AccountType fromCode(String code) {
        for (AccountType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown account type code: " + code);
    }
}
