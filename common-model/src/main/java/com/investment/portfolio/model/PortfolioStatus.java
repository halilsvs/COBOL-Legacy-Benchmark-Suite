package com.investment.portfolio.model;

/**
 * Portfolio status matching COBOL PORTFLIO copybook
 * A = Active, C = Closed, S = Suspended
 */
public enum PortfolioStatus {
    ACTIVE("A", "Active"),
    CLOSED("C", "Closed"),
    SUSPENDED("S", "Suspended");

    private final String code;
    private final String description;

    PortfolioStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static PortfolioStatus fromCode(String code) {
        for (PortfolioStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown portfolio status code: " + code);
    }
}
