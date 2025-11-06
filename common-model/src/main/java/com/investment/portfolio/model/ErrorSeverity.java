package com.investment.portfolio.model;

/**
 * Error severity levels matching COBOL ERRHAND copybook
 */
public enum ErrorSeverity {
    INFO(1, "Information"),
    WARNING(2, "Warning"),
    ERROR(3, "Error"),
    SEVERE(4, "Severe"),
    CRITICAL(5, "Critical");

    private final int level;
    private final String description;

    ErrorSeverity(int level, String description) {
        this.level = level;
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }

    public static ErrorSeverity fromLevel(int level) {
        for (ErrorSeverity severity : values()) {
            if (severity.level == level) {
                return severity;
            }
        }
        throw new IllegalArgumentException("Unknown error severity level: " + level);
    }
}
