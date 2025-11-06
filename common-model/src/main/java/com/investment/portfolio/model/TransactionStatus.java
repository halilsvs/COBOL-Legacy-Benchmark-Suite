package com.investment.portfolio.model;

/**
 * Transaction status matching COBOL TRNREC copybook
 * P = Pending, D = Done, F = Failed, R = Reversed
 */
public enum TransactionStatus {
    PENDING("P", "Pending"),
    DONE("D", "Done"),
    FAILED("F", "Failed"),
    REVERSED("R", "Reversed");

    private final String code;
    private final String description;

    TransactionStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static TransactionStatus fromCode(String code) {
        for (TransactionStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown transaction status code: " + code);
    }
}
