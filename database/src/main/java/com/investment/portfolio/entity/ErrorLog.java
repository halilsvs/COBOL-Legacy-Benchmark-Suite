package com.investment.portfolio.entity;

import com.investment.portfolio.model.ErrorSeverity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Error Log entity matching DB2 ERRLOG table
 */
@Entity
@Table(name = "ERRLOG", indexes = {
    @Index(name = "ERRLOG_IX1", columnList = "processDate, errorSeverity")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(ErrorLog.ErrorLogId.class)
public class ErrorLog {

    @Id
    @Column(name = "error_timestamp", nullable = false)
    private LocalDateTime errorTimestamp;

    @Id
    @Column(name = "program_id", length = 8, nullable = false)
    private String programId;

    @Column(name = "error_type", length = 1)
    private String errorType; // S=System, A=Application, D=Data

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "error_severity")
    private ErrorSeverity errorSeverity;

    @Column(name = "error_code", length = 8)
    private String errorCode;

    @Column(name = "error_message", length = 200)
    private String errorMessage;

    @Column(name = "process_date")
    private LocalDate processDate;

    @Column(name = "process_time")
    private LocalTime processTime;

    @Column(name = "user_id", length = 8)
    private String userId;

    @Column(name = "additional_info", length = 500)
    private String additionalInfo;

    @PrePersist
    protected void onCreate() {
        if (errorTimestamp == null) {
            errorTimestamp = LocalDateTime.now();
        }
        if (processDate == null) {
            processDate = LocalDate.now();
        }
        if (processTime == null) {
            processTime = LocalTime.now();
        }
    }

    /**
     * Composite key class for ErrorLog
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorLogId implements Serializable {
        private LocalDateTime errorTimestamp;
        private String programId;
    }
}
