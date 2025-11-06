package com.investment.portfolio.model;

/**
 * Return codes matching COBOL RTNCODE copybook
 */
public enum ReturnCode {
    SUCCESS(0, "Success"),
    WARNING(4, "Warning"),
    ERROR(8, "Error"),
    SEVERE(12, "Severe Error"),
    CRITICAL(16, "Critical Error");

    private final int code;
    private final String description;

    ReturnCode(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ReturnCode fromCode(int code) {
        for (ReturnCode rc : values()) {
            if (rc.code == code) {
                return rc;
            }
        }
        throw new IllegalArgumentException("Unknown return code: " + code);
    }
}
